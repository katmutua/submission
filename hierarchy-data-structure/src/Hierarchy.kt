interface Hierarchy {
    /** The number of nodes in the hierarchy. */
    val size: Int

    /**
     * Returns the unique ID of the node identified by the hierarchy index.
     * The depth for this node will be `depth(index)`.
     * @param index must be non-negative and less than [size]
     * */
    fun nodeId(index: Int): Int

    /**
     * Returns the depth of the node identified by the hierarchy index.
     * The unique ID for this node will be `nodeId(index)`.
     * @param index must be non-negative and less than [size]
     * */
    fun depth(index: Int): Int

    fun formatString(): String {
        return (0 until size).joinToString(
            separator = ", ",
            prefix = "[",
            postfix = "]"
        ) { i -> "${nodeId(i)}:${depth(i)}" }
    }


}

/*
  Support polymorphism by allowing different hierarchy implementations
  to determine how the filtered implementation is created
 */
interface HierarchyFactory : Hierarchy {
    fun createHierarchy(nodeIds: IntArray, depths: IntArray): Hierarchy
}

/**
 * A node is present in the filtered hierarchy if its node ID passes
 * the predicate and all of its ancestors pass it as well.
 *
 * Additional considerations for polymorphism is done for this filter extension
 */
fun Hierarchy.filter(nodeIdPredicate: (Int) -> Boolean): Hierarchy {
    val filteredNodeIds = IntArray(size)
    val filteredDepths = IntArray(size)
    var filteredSize = 0
    var rejectedDepth: Int? = null

    for (index in 0 until size) {
        val currentDepth = depth(index)

        if (rejectedDepth != null && currentDepth > rejectedDepth) {
            continue
        }

        val currentNodeId = nodeId(index)
        if (!nodeIdPredicate(currentNodeId)) {
            rejectedDepth = currentDepth
            continue
        }

        rejectedDepth = null
        filteredNodeIds[filteredSize] = currentNodeId
        filteredDepths[filteredSize] = currentDepth
        filteredSize++
    }

    val nodeIds = if (filteredSize == size) {
        filteredNodeIds
    } else {
        filteredNodeIds.copyOf(filteredSize)
    }

    val depths = if (filteredSize == size) {
        filteredDepths
    } else {
        filteredDepths.copyOf(filteredSize)
    }

    return if (this is HierarchyFactory) {
        createHierarchy(nodeIds, depths)
    } else {
        ArrayBasedHierarchy(nodeIds, depths)
    }
}

