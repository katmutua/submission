[![CI with Maven](https://github.com/katmutua/submission/actions/workflows/blank.yml/badge.svg)](https://github.com/katmutua/submission/actions/workflows/blank.yml)

## Hierarchy Data Structure

___

### Data stored

The hierarchy data structure stores a forest or rather a collection of ordered trees.

The position of a node in the array and its associated depth determine its parent.

For instance the valid forest with two trees each with unique nodes

```kotlin
 val hierarchy: Hierarchy = ArrayBasedHierarchy(
    intArrayOf(1, 2, 3, 4, 67, 100, 5),
    intArrayOf(0, 1, 1, 1,  2,  0,  1)
)


/* 
Yields two trees 
        1                   100
     /  \  \                /
   2   3    4              5 
            / 
           67
 */
``` 

Each node is unique (no duplicated nodes)

__________________

##### Interface - Hierarchy

###### Key attributes

| Attribute | Type |              Description               |
|:----------|:----:|:--------------------------------------:|
| size      | Int  | total number of nodes in the hierarchy |

###### Methods

| Methods            |                     Description                      | Return Type |
|:-------------------|:----------------------------------------------------:|:-----------:|
| nodeId(index: Int) | returns the unique id of the node at the given index |     Int     |
| depth(index: Int)  |   returns the depth of the node at the given index   |     Int     |
| formatString()     |  return a readable representation of the  hierarchy  |   String    |   

__________

##### Concrete implementation 1:  ArrayBasedHierarchy implements Hierarchy

| Attribute |   Type   |                                  Description | 
|:----------|:--------:|---------------------------------------------:|
| myNodeIds | IntArray |           unique nodes in preorder DFS order |
| myDepths  | IntArray |             depth of each corresponding node | 
| size      |   Int    | number of nodes; derived from myNodeIds.size | 

##### Extensions to interface Hierarchy

| Methods |                                                Description                                                | Return Type | 
|:--------|:---------------------------------------------------------------------------------------------------------:|:-----------:|
| filter  | Returns a Hierarchy containing only nodes that pass the predicate provided all their ancestors pass it too |  Hierarchy  |

________________

Example Usage:

```kotlin
    hierarchy.filter { nodeId -> nodeId %2 == 0 }
```


Filter Implementation Approach 
- Start from the root and evaluate the predicate.
- Continue traversing the nodes in a preorder DFS traversal visiting each node only if the parent of that node matches the predicate 


Additional considerations to allow room for extension of the filter function
- In order to allow for polymorphism or the hierarchy data structure an extra interface was added to allow the filter method to a accommodate any future additional Hierarchy types 
- The following additional interface was added 
```kotlin
interface HierarchyFactory : Hierarchy {
    fun createHierarchy(nodeIds: IntArray, depths: IntArray): Hierarchy
}

```
- It allows room for other Hierarchy types to rebuild filter results or into their relevant types  