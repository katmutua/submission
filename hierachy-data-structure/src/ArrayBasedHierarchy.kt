class ArrayBasedHierarchy(
    private val myNodeIds: IntArray,
    private val myDepths: IntArray,
) : Hierarchy {
    override val size: Int = myDepths.size

    override fun nodeId(index: Int): Int = myNodeIds[index]

    override fun depth(index: Int): Int = myDepths[index]

    override fun filter(nodeIdPredicate: (Int) -> Boolean): Hierarchy {
        val filteredNodeIds = IntArray(size)
        val filteredDepths = IntArray(size)

        var filteredSize = 0 // can be reassigned later
        var rejectedDepth: Int? = null // can be reassigned later

        // iterate over list of nodes
        for(index in 0 until size) {
            val currentDepth = depth(index) // use class method to get depth of current node

            // skip the descendants of a rejected node
            // move on to next node
            if(rejectedDepth != null && currentDepth > rejectedDepth) {
                continue
            }

            val currentNodeId = nodeId(index) // use class method to get current node's hierarchy index

            if(!nodeIdPredicate(currentNodeId)) { // check if current node matches the predicate
                rejectedDepth = currentDepth
                continue
            }

           // retain the matching node
            rejectedDepth = null
            filteredNodeIds[filteredSize] = currentNodeId
            filteredDepths[filteredSize] = currentDepth
            filteredSize++
        }
        return ArrayBasedHierarchy(
            filteredNodeIds.copyOf(filteredSize),
            filteredDepths.copyOf(filteredSize)
        )
    }
}