##  Hierarchy Data Structure

###  Data stored 
A collection of trees. Each node is unique (no duplicated nodes)

__________________
##### Interface - Hierarchy

######  Key attributes
| Attribute| Type| Description |
| :--- | :---: |:---: |
|  size|Int|total number of nodes |

######  Methods
| Methods| Description |Return Type|
| :--- | :---: | :---: |
| nodeId(index: Int)| returns the unique id of the node identified by the hierarchy index              | Int            |
| depth(index: Int) | returns the depth of the node identified by the hierarchy index                   |Int           |
| filter |abstract method  |_             |
| formatString()  |return a readable output for the hierarchy |  String          |   


__________
##### Concrete implementation 1:  ArrayBasedHierarchy implements Hierarchy

| Attribute| Type| Description |Return Type |
| :--- | :---: | ---: |---: |
| myNodeIds| IntArray | unique nodes in DFS order  | Int |
| myDepths | IntArray | depth of each corresponding node |Int |

##### Extensions to interface methods 
| Methods|Description | Return Type | 
| :--- | :---: |:---: |
|  filter|  Returns a hierachy containing only nodes that pass the predicate along with all their ancestors  |IntArray |

________________


