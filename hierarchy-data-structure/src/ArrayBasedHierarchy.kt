class ArrayBasedHierarchy(
    private val myNodeIds: IntArray,
    private val myDepths: IntArray,
) : Hierarchy {
    override val size: Int = myDepths.size

    init {
        require(myNodeIds.size == myDepths.size) {
            if (myDepths.size > myNodeIds.size) {
                "Each depth must have a corresponding node"
            } else {
                "Each node must have a corresponding depth"
            }
        }

        val seenIds = HashSet<Int>()
        var prevDepth = -1

        for ((index, depth) in myDepths.withIndex()) {
            require(depth in 0..(prevDepth + 1)) { "Invalid depth at index $index" }

            val id = myNodeIds[index]
            require(seenIds.add(id)) { "Duplicate node id $id at index $index" }
            prevDepth = depth
        }

    }

    override fun nodeId(index: Int): Int = myNodeIds[index]

    override fun depth(index: Int): Int = myDepths[index]
}