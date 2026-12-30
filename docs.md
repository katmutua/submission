## Hierarchy Data Structure

___

### Data stored

The hierarchy data structure stores a forest or rather a collection of ordered trees.

The position of a node in the array and its associated depth determine its parent.

For instance the valid forest with one tree with four nodes

```kotlin
 val hierarchy: Hierarchy = ArrayBasedHierarchy(
    intArrayOf(1, 2, 3, 4),
    intArrayOf(0, 1, 1, 2)
)


/* 
Yields 
    1       
    |_2_3 
        |  
        4 
    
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
| filter  | Returns a hierachy containing only nodes that pass the predicate provided all their ancestors pass it too |  Hierarchy  |

________________

Example Usage:

```kotlin
    hierarchy.filter(nodeId -> nodeId % 2 == 0)
```
