class ArrayBasedHierarchy(
    private val myNodeIds: IntArray,
    private val myDepths: IntArray,
) : Hierarchy {
    override val size: Int = myDepths.size

    override fun nodeId(index: Int): Int = myNodeIds[index]

    override fun depth(index: Int): Int = myDepths[index]

    override fun filter(nodeIdPredicate: (Int) -> Boolean): Hierarchy {
        val nodesIdsMatchingPredicate = mutableListOf<Int>()
        val depths = mutableListOf<Int>()

        // iterate over list of nodes
        for(index in 0 until size) {
            val currNodeId  = nodeId(index)

            if(nodeIdPredicate(currNodeId)) {
                nodesIdsMatchingPredicate.add(currNodeId)
                depths.add(currNodeId)
            }
        }
        return ArrayBasedHierarchy(nodesIdsMatchingPredicate.toIntArray(), depths.toIntArray())
    }
}