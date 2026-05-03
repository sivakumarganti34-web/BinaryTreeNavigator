package com.binarytree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

    private BinaryTree tree;

    @BeforeEach
    void setUp() {
        tree = new BinaryTree();
        // Build:      50
        //           /    \
        //          30    70
        //         / \   / \
        //        20 40 60  80
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
            tree.insert(v);
        }
    }

    // ── Insert / Search ──────────────────────────────────

    @Test
    void testSearchExisting() {
        assertTrue(tree.search(50));
        assertTrue(tree.search(20));
        assertTrue(tree.search(80));
    }

    @Test
    void testSearchMissing() {
        assertFalse(tree.search(99));
        assertFalse(tree.search(-1));
    }

    @Test
    void testInsertAndSearch() {
        tree.insert(55);
        assertTrue(tree.search(55));
    }

    @Test
    void testInsertDuplicateIgnored() {
        int before = tree.nodeCount();
        tree.insert(50); // duplicate
        assertEquals(before, tree.nodeCount());
    }

    // ── Delete ───────────────────────────────────────────

    @Test
    void testDeleteLeaf() {
        tree.delete(20);
        assertFalse(tree.search(20));
        assertEquals(6, tree.nodeCount());
    }

    @Test
    void testDeleteNodeWithOneChild() {
        tree.insert(25);
        tree.delete(20); // 20 has one child (25)
        assertFalse(tree.search(20));
        assertTrue(tree.search(25));
    }

    @Test
    void testDeleteNodeWithTwoChildren() {
        tree.delete(30); // has left=20, right=40
        assertFalse(tree.search(30));
        assertTrue(tree.search(20));
        assertTrue(tree.search(40));
    }

    @Test
    void testDeleteRoot() {
        tree.delete(50);
        assertFalse(tree.search(50));
        assertEquals(6, tree.nodeCount());
    }

    // ── Traversals ───────────────────────────────────────

    @Test
    void testInOrder() {
        assertEquals(List.of(20, 30, 40, 50, 60, 70, 80), tree.inOrder());
    }

    @Test
    void testPreOrder() {
        assertEquals(List.of(50, 30, 20, 40, 70, 60, 80), tree.preOrder());
    }

    @Test
    void testPostOrder() {
        assertEquals(List.of(20, 40, 30, 60, 80, 70, 50), tree.postOrder());
    }

    @Test
    void testLevelOrder() {
        List<List<Integer>> levels = tree.levelOrder();
        assertEquals(List.of(50),       levels.get(0));
        assertEquals(List.of(30, 70),   levels.get(1));
        assertEquals(List.of(20, 40, 60, 80), levels.get(2));
    }

    // ── Tree Properties ──────────────────────────────────

    @Test
    void testHeight() {
        assertEquals(2, tree.height());
    }

    @Test
    void testNodeCount() {
        assertEquals(7, tree.nodeCount());
    }

    @Test
    void testDepth() {
        assertEquals(0, tree.depth(50));
        assertEquals(1, tree.depth(30));
        assertEquals(2, tree.depth(20));
        assertEquals(-1, tree.depth(999));
    }

    // ── Path ─────────────────────────────────────────────

    @Test
    void testPathToNode() {
        assertEquals(List.of(50, 30, 20), tree.pathToNode(20));
        assertEquals(List.of(50, 70, 80), tree.pathToNode(80));
        assertEquals(List.of(50),         tree.pathToNode(50));
    }

    @Test
    void testPathToMissingNode() {
        assertTrue(tree.pathToNode(999).isEmpty());
    }

    // ── LCA ──────────────────────────────────────────────

    @Test
    void testLCA() {
        assertEquals(30, tree.lowestCommonAncestor(20, 40));
        assertEquals(50, tree.lowestCommonAncestor(20, 80));
        assertEquals(70, tree.lowestCommonAncestor(60, 80));
        assertEquals(50, tree.lowestCommonAncestor(30, 70));
    }

    @Test
    void testLCAWithMissingNode() {
        assertEquals(-1, tree.lowestCommonAncestor(20, 999));
    }

    // ── Empty tree edge cases ────────────────────────────

    @Test
    void testEmptyTree() {
        BinaryTree empty = new BinaryTree();
        assertFalse(empty.search(1));
        assertEquals(-1, empty.height());
        assertEquals(0,  empty.nodeCount());
        assertTrue(empty.inOrder().isEmpty());
        assertTrue(empty.levelOrder().isEmpty());
    }
}
