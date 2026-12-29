import kotlin.test.Test
import kotlin.test.assertEquals

class FilterTest {

    @Test
    fun `filter returns an empty hierarchy when the hierarchy empty`() {
        val hierarchyWithNoMatches = ArrayBasedHierarchy(
            intArrayOf(), // empty forest
            intArrayOf()
        )

        val filteredHierarchy = hierarchyWithNoMatches.filter { nodeId -> nodeId % 5 == 0 }
        assertEquals(0, filteredHierarchy.size)
    }

    @Test
    fun `filter returns an empty hierarchy when no nodes satisfy the predicate`() {
        val hierarchyWithNoMatches = ArrayBasedHierarchy(
            intArrayOf(2, 4, 3, 6, 1),
            intArrayOf(0, 0, 0, 0, 0)
        )

        val filteredHierarchy = hierarchyWithNoMatches.filter { nodeId -> nodeId % 5 == 0 }
        assertEquals(0, filteredHierarchy.size)
    }

    @Test
    fun `filter retains a node that passes a predicate for a single forest`() {
        val hierarchyWithSingleMatch = ArrayBasedHierarchy(
            intArrayOf(1, 2), // a forest with one tree
            intArrayOf(0, 1)
        )

        val filteredHierarchy = hierarchyWithSingleMatch.filter { nodeId -> nodeId < 2 }
        assertEquals(1, filteredHierarchy.size)
        assertEquals(1, filteredHierarchy.nodeId(0))
        assertEquals(1, filteredHierarchy.depth(0))
    }


    @Test
    fun `filter excludes a matching child when its parent fails the predicate`() {
        val hierarchyWithNoMatches = ArrayBasedHierarchy(
            intArrayOf(1, 2), // simple hierarchy
            intArrayOf(0, 1)
        )

        val filteredHierarchy = hierarchyWithNoMatches.filter { nodeId -> nodeId % 5 == 0 }
        assertEquals(0, filteredHierarchy.size)
    }

//    @Test
//    fun `filter excludes a matching grandchild when its parent fails the predicate`() {
//        val unfiltered: Hierarchy = ArrayBasedHierarchy(
//            intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11),
//            intArrayOf(0, 1, 2, 3, 1, 0, 1, 0, 1, 1, 2))
//
//
//        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
//
//        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
//            intArrayOf(1, 2, 5, 8, 10, 11),
//            intArrayOf(0, 1, 1, 0, 1, 2))
//        assertEquals(filteredExpected.formatString(), filteredActual.formatString())
//    }
}
