### Operating environment context for the code 
1. Highly concurrent 
2. High load 
    - thousands of reads per second
    - hundreds of writes per second  
    - concurrent threads 

#### REVIEW 
The following issues have been identified with the current implementation 
#### 1. Cache capacity limit is not defined and there is no eviction policy 

Consider the calculation below 

```
600 unique writes per second
TTL set to 60 seconds 

// after only 60 seconds 
Total live entries cached ->  600 * 60 = 36,000
// after an hr 
Total stored entries ->  600 * 3600 = 2,160,000
```

- Without any cleanup efforts or implementation of an eviction policy, this would result in quite a number of entries being stored long after cache entries have expired 

Potential Production Risks
- poor application performance during high traffic 
- increased memory usage 
- increased garbage collection frequency 

##### proposal: 
1. add a configurable limit 
2. add logic to determine when the cache is full e.g. the cache is full if  `cache size >= capacity`
3. define what happens when the cache is full. e.g. use LRU approach where the least recently used item is removed to make room for in the cache  and the last accessed item is added at the end of the queue.
4. ensure that the insertion operation takes into account the cache capacity configured and is well coordinated with the eviction and capacity adjustment policy

____
#### 2. The get(key: K) never removes or evicts expired entries
Consider the example below 

```kotlin
 cache.put("item1", 10)
 cache.put("item2", 20)
 cache.put("item3", 30)
 
 // cache.size() would return 3 
 // expire after 60 seconds 
 Thread.sleep(60_000) 
 
 // printing any of the three values above would return null 
 println(cache.get("item3")) // null
 println(cache.size()) // 3
 // caching another item will show an incremented cache 
cache.put("item4", 30)
// cache.size() would return 4 
```
Garbage collection does not remove the lingering entries because the cache still has strong references on these entries 

Potential Production Risks
- exorbitant memory growth as new cache items are added 
- increased garbage collection pressure and poor application performance (high latency) 
- risk of out of memory application failures
#### proposal
- follow through with the recommendations above regarding defining an eviction policy which would take care of how we make space for new items in the cache and evict older entries
- remove an expired item when there is an attempt to retrieve it (lazy eviction)
- operational enhancement ->  scheduling a task to remove expired items at regular intervals 

___
#### 3. possible race conditions for cache reads and writes

- The ConcurrentHashMap data structure provides thread safe individual operations
- A thread can retrieve an entry that another thread then updates before the expiration check is completed 

Potential Production Risks
- Threads might end up retrieving older values during a concurrent update which might lead to unnecessary cache misses or increased requests to downstream services

##### proposal: 
- If a strong requirement for consistency is required, use ConcurrentHashMap.computeIfPresent() to check for expiration and remove 
entries  in one atomic operation


____
#### 4.  The current implementation of `size` includes expired entries 
- Since there is no clear eviction policy and eviction of expired items, the calculation of size of the cache is always misleading as it includes expired entries 

Potential Production Risks
- misleading cache utilization metrics 
- incorrect capacity management decisions 

##### proposal
 - Remove expired entries regularly as indicated above 

____
#### 5. Time calculations using System.currentTimeMillis() are susceptible to system clock adjustments 

- currentTimeMillis() indicates current wall clock timestamps and nanoTime() helps determine how much time has elapsed 
- nanoTime() is immune to OS clock changes but currentTimeMillis() is not 

Potential Production Risks
- expired cache entries remaining accessible 
- valid entries being marked as expired 

##### proposal: 
Update the time calculations to use nanoTime()
```kotlin
    // When declaring the ttl 
     private val ttlNanos = TimeUnit.SECONDS.toNanos(60)

    // In -> put(key: K, value: V) { 
    cache[key] = CacheEntry(value, System.nanoTime())
    //    ...
    // In  ->  get(key: K): V? {
    if (System.nanoTime() - entry.timestamp < ttlNanos) {
        return entry.value
    }
```
____
#### 6. Poor handling of null keys and null values 
- With the current implementation, there are inadequate guardrails to safeguard for keys and values

- For instance 
>> null keys compile but are an issue at runtime
```kotlin
   val cache  = SimpleCache<String?, String>()
   cache.put(null, "item6") // thows a null pointer exception 
   cache.get(null) // throws a null pointer exception
```

>> null values make nullable values ambiguous 
```kotlin
   val cache  = SimpleCache<String?, String>()
   cache.put("stored", null) 
   cache.get("stored") // returns null 
   cache.get("nonExistent") // returns null
```

##### proposal 
    - enforce non-null keys at compile time for both the keys and values 
``` kotlin
    class SimpleCache<K:Any, V:Any>
```

