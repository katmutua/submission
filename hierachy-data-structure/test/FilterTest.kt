import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FilterTest {

    @Test
    fun `filter returns an empty hierarchy when the input is empty`() {
        val hierarchyWithNoMatches: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(), // empty forest
            intArrayOf()
        )

        val filteredActual: Hierarchy = hierarchyWithNoMatches.filter { nodeId -> nodeId % 5 == 0 }
        val expectedFilteredHierarchy: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )
        assertEquals(0, filteredActual.size)
        assertEquals(expectedFilteredHierarchy.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter returns an empty hierarchy when no nodes satisfy the predicate`() {
        val hierarchyWithNoMatches: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(2, 4, 3, 6, 1),
            intArrayOf(0, 0, 0, 0, 0)
        )

        val filteredActual: Hierarchy = hierarchyWithNoMatches.filter { nodeId -> nodeId % 5 == 0 }
        val expectedFilteredHierarchy: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )
        assertEquals(0, filteredActual.size)
        assertEquals(expectedFilteredHierarchy.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter propagates predicate computation errors`() {
        val hierarchy: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(0, 2, 3, 4, 5),
            intArrayOf(0, 1, 2, 2, 1 )
        )
        assertFailsWith <ArithmeticException >  {
            hierarchy.filter { nodeId ->  10 / nodeId > 0 } //  throws ArithmeticException: / by zero.
        }
    }


    @Test
    fun `filter retains a node and excludes non-matching child nodes`() {
        val hierarchyWithSingleMatch: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2), // a forest with one tree
            intArrayOf(0, 1)
        )

        val filteredActual: Hierarchy = hierarchyWithSingleMatch.filter { nodeId -> nodeId < 2 }
        val expectedFilteredHierarchy: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1),
            intArrayOf(0)
        )

        assertEquals(1, filteredActual.size)
        assertEquals(1, filteredActual.nodeId(0))
        assertEquals(0, filteredActual.depth(0))
        assertEquals(expectedFilteredHierarchy.formatString(), filteredActual.formatString())
    }


    @Test
    fun `filter removes rejected nodes and their descendants`() {
        val hierarchyWithNoMatches: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2), // simple hierarchy
            intArrayOf(0, 1)
        )

        val filteredActual: Hierarchy = hierarchyWithNoMatches.filter { nodeId -> nodeId > 1 }
        val expectedFilteredHierarchy: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )

        assertEquals(0, filteredActual.size)
        assertEquals(expectedFilteredHierarchy.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter excludes a matching grandchild when its parent fails the predicate`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11),
            intArrayOf(0, 1, 2, 3, 1, 0, 1, 0, 1, 1, 2)
        )


        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 5, 8, 10, 11),
            intArrayOf(0, 1, 1, 0, 1, 2)
        )
        assertEquals(6, filteredActual.size)
        assertEquals(filteredExpected.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter returns all nodes in order when all the nodes match the predicate`() {
        val hierarchyWithAllMatches: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 3, 4),
            intArrayOf(0, 1, 2, 0)
        )

        val filteredActual: Hierarchy = hierarchyWithAllMatches.filter { nodeId -> nodeId > 0 }
        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 3, 4),
            intArrayOf(0, 1, 2, 0)
        )
        assertEquals(filteredExpected.formatString(), filteredActual.formatString())
    }
}