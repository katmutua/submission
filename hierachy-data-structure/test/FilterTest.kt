import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FilterTest {
    @Test
    fun `filter throws an exception for invalid ArrayBasedHierarchy`() {
        val missingDepthException = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2, 3), intArrayOf())
        }
        val missingNodesException = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(), intArrayOf(0, 1))
        }
        val depthOfFirstNodeNotZeroException = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2, 3), intArrayOf(1, 1, 2))
        }
        val moreDepthsThanNodes = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2), intArrayOf(0, 1, 0))
        }

        val duplicatedNodeException = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2, 2), intArrayOf(0, 1, 1))
        }
        val negativeIndexForDepthException = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2, 2), intArrayOf(0, -1, 1))
        }
        val indexGreaterThanSizeException = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2, 3), intArrayOf(0, 1, 15))
        }
        val moreNodesThanDepthException = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2, 3), intArrayOf(0, 1))
        }

        val depthIncreasesByMoreThanOneLevel = assertFailsWith<IllegalArgumentException> {
            ArrayBasedHierarchy(intArrayOf(1, 2, 3), intArrayOf(0, 2, 0))
        }
        assertEquals("Each node must have a corresponding depth", missingDepthException.message)
        assertEquals("Each depth must have a corresponding node", missingNodesException.message)

        assertEquals("Each node must have a corresponding depth", moreNodesThanDepthException.message)
        assertEquals("Each depth must have a corresponding node", moreDepthsThanNodes.message)

        assertEquals("Invalid depth at index 0", depthOfFirstNodeNotZeroException.message)
        assertEquals("Duplicate node id 2 at index 2", duplicatedNodeException.message)

        assertEquals("Invalid depth at index 1", negativeIndexForDepthException.message)
        assertEquals("Invalid depth at index 2", indexGreaterThanSizeException.message)
        assertEquals("Invalid depth at index 1", depthIncreasesByMoreThanOneLevel.message)
    }

    @Test
    fun `filter does not invoke predicate for empty Hierarchy`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )

        val filteredActual: Hierarchy = unfiltered.filter {
            // avoid redundant object creation
            error("Predicate should not be called")
        }
        assertEquals(0, filteredActual.size)
        assertEquals("[]", filteredActual.formatString())
    }

    @Test
    fun `filter invokes the predicate in the correct order`() {
        // expect pre-order traversal
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(5, 3, 8, 2),
            intArrayOf(0, 1, 2, 1)
        )

        val invokedNodes = mutableListOf<Int>()
        unfiltered.filter { nodeId ->
            invokedNodes.add(nodeId)
            true
        }

        assertEquals(4, invokedNodes.size)
        assertEquals(listOf(5, 3, 8, 2), invokedNodes)
    }

    @Test
    fun `filter does not invoke predicate on descendants of rejected nodes`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 3, 4, 2),
            intArrayOf(0, 1, 2, 1)
        )

        val invokedNodes = mutableListOf<Int>()
        unfiltered.filter { nodeId ->
            invokedNodes.add(nodeId)
            nodeId % 3 != 0
        }

        assertEquals(3, invokedNodes.size)
        assertEquals(listOf(1, 3, 2), invokedNodes)
    }


    @Test
    fun `filter returns an empty hierarchy when no nodes satisfy the predicate`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(2, 4, 3, 6, 1),
            intArrayOf(0, 0, 0, 0, 0)
        )

        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 5 == 0 }
        val expectedFilteredHierarchy: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )
        assertEquals(0, filteredActual.size)
        assertEquals(expectedFilteredHierarchy.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter propagates predicate computation errors`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(0, 2, 3, 4, 5),
            intArrayOf(0, 1, 2, 2, 1)
        )
        assertFailsWith<ArithmeticException> {
            unfiltered.filter { nodeId -> 10 / nodeId > 0 }
        }
    }

    @Test
    fun `filter retains a node and excludes non-matching child nodes`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2),
            intArrayOf(0, 1)
        )

        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId < 2 }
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
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2), // simple hierarchy
            intArrayOf(0, 1)
        )

        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId > 1 }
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
    fun `filter handles single matching root as expected`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(23),
            intArrayOf(0)
        )

        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 5 > 2 }
        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(23),
            intArrayOf(0)
        )
        assertEquals(1, filteredActual.size)
        assertEquals(filteredExpected.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter handles single non-matching root as expected`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(19),
            intArrayOf(0)
        )

        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 18 > 2 }
        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )
        assertEquals(0, filteredActual.size)
        assertEquals(filteredExpected.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter handles multiple trees with consecutively rejectable subtrees`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(4, 5, 8, 7, 3, 12),
            intArrayOf(0, 1, 0, 1, 0, 1)
        )

        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 == 0 }
        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(3, 12),
            intArrayOf(0, 1)
        )
        assertEquals(2, filteredActual.size)
        assertEquals(filteredExpected.formatString(), filteredActual.formatString())
    }

    @Test
    fun `filter returns all nodes in order when all the nodes match the predicate`() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 3, 4),
            intArrayOf(0, 1, 2, 0)
        )

        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId > 0 }
        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 3, 4),
            intArrayOf(0, 1, 2, 0)
        )
        assertEquals(filteredExpected.formatString(), filteredActual.formatString())
    }
}