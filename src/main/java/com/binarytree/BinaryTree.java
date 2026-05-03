package com.binarytree;

import java.util.*;

/**
 * Binary Tree implementation with multiple navigation/traversal strategies.
 *
 * Supported operations:
 *  - Insert (BST ordering)
 *  - Search
 *  - Delete
 *  - Traversals: In-order, Pre-order, Post-order, Level-order (BFS)
 *  - Tree height, depth of a node, node count
 *  - Path from root to a target node
 *  - Lowest Common Ancestor (LCA)
 */
public class BinaryTree {

    private TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    // ─────────────────────────────────────────────
    // INSERT (BST ordering)
    // ─────────────────────────────────────────────

    public void insert(int value) {
        root = insertRec(root, value);
    }

    private TreeNode insertRec(TreeNode node, int value) {
        if (node == null) return new TreeNode(value);
        if (value < node.value)      node.left  = insertRec(node.left,  value);
        else if (value > node.value) node.right = insertRec(node.right, value);
        // duplicate values are ignored
        return node;
    }

    // ─────────────────────────────────────────────
    // SEARCH
    // ─────────────────────────────────────────────

    public boolean search(int value) {
        return searchRec(root, value);
    }

    private boolean searchRec(TreeNode node, int value) {
        if (node == null) return false;
        if (node.value == value) return true;
        return value < node.value
                ? searchRec(node.left,  value)
                : searchRec(node.right, value);
    }

    // ─────────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────────

    public void delete(int value) {
        root = deleteRec(root, value);
    }

    private TreeNode deleteRec(TreeNode node, int value) {
        if (node == null) return null;

        if (value < node.value) {
            node.left = deleteRec(node.left, value);
        } else if (value > node.value) {
            node.right = deleteRec(node.right, value);
        } else {
            // Node found
            if (node.left == null)  return node.right;
            if (node.right == null) return node.left;

            // Node has two children: replace with in-order successor
            node.value = minValue(node.right);
            node.right = deleteRec(node.right, node.value);
        }
        return node;
    }

    private int minValue(TreeNode node) {
        int min = node.value;
        while (node.left != null) {
            min = node.left.value;
            node = node.left;
        }
        return min;
    }

    // ─────────────────────────────────────────────
    // TRAVERSALS
    // ─────────────────────────────────────────────

    /** Left → Root → Right */
    public List<Integer> inOrder() {
        List<Integer> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inOrderRec(node.left, result);
        result.add(node.value);
        inOrderRec(node.right, result);
    }

    /** Root → Left → Right */
    public List<Integer> preOrder() {
        List<Integer> result = new ArrayList<>();
        preOrderRec(root, result);
        return result;
    }

    private void preOrderRec(TreeNode node, List<Integer> result) {
        if (node == null) return;
        result.add(node.value);
        preOrderRec(node.left, result);
        preOrderRec(node.right, result);
    }

    /** Left → Right → Root */
    public List<Integer> postOrder() {
        List<Integer> result = new ArrayList<>();
        postOrderRec(root, result);
        return result;
    }

    private void postOrderRec(TreeNode node, List<Integer> result) {
        if (node == null) return;
        postOrderRec(node.left, result);
        postOrderRec(node.right, result);
        result.add(node.value);
    }

    /** Breadth-First Search (level by level) */
    public List<List<Integer>> levelOrder() {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode current = queue.poll();
                level.add(current.value);
                if (current.left  != null) queue.offer(current.left);
                if (current.right != null) queue.offer(current.right);
            }
            result.add(level);
        }
        return result;
    }

    // ─────────────────────────────────────────────
    // TREE PROPERTIES
    // ─────────────────────────────────────────────

    /** Height = number of edges on longest root-to-leaf path */
    public int height() {
        return heightRec(root);
    }

    private int heightRec(TreeNode node) {
        if (node == null) return -1;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    /** Total number of nodes */
    public int nodeCount() {
        return countRec(root);
    }

    private int countRec(TreeNode node) {
        if (node == null) return 0;
        return 1 + countRec(node.left) + countRec(node.right);
    }

    /** Depth of a given value (root = 0). Returns -1 if not found. */
    public int depth(int value) {
        return depthRec(root, value, 0);
    }

    private int depthRec(TreeNode node, int value, int currentDepth) {
        if (node == null) return -1;
        if (node.value == value) return currentDepth;
        int left  = depthRec(node.left,  value, currentDepth + 1);
        if (left != -1) return left;
        return depthRec(node.right, value, currentDepth + 1);
    }

    // ─────────────────────────────────────────────
    // PATH FROM ROOT TO TARGET NODE
    // ─────────────────────────────────────────────

    /**
     * Returns the path (list of values) from root to the target node.
     * Returns empty list if target is not found.
     */
    public List<Integer> pathToNode(int target) {
        List<Integer> path = new ArrayList<>();
        findPath(root, target, path);
        return path;
    }

    private boolean findPath(TreeNode node, int target, List<Integer> path) {
        if (node == null) return false;
        path.add(node.value);
        if (node.value == target) return true;
        if (findPath(node.left, target, path) || findPath(node.right, target, path))
            return true;
        path.remove(path.size() - 1);
        return false;
    }

    // ─────────────────────────────────────────────
    // LOWEST COMMON ANCESTOR (LCA)
    // ─────────────────────────────────────────────

    /**
     * Returns the value of the Lowest Common Ancestor of nodes a and b.
     * Returns -1 if either node is not present.
     */
    public int lowestCommonAncestor(int a, int b) {
        if (!search(a) || !search(b)) return -1;
        TreeNode lca = lcaRec(root, a, b);
        return lca != null ? lca.value : -1;
    }

    private TreeNode lcaRec(TreeNode node, int a, int b) {
        if (node == null) return null;
        if (node.value == a || node.value == b) return node;

        TreeNode left  = lcaRec(node.left,  a, b);
        TreeNode right = lcaRec(node.right, a, b);

        if (left != null && right != null) return node;
        return left != null ? left : right;
    }

    // ─────────────────────────────────────────────
    // UTILITY – PRETTY PRINT
    // ─────────────────────────────────────────────

    /**
     * Prints the tree visually sideways (right → root → left),
     * indented by depth. Useful for quick inspection.
     */
    public void printTree() {
        printRec(root, "", 0);
    }

    private void printRec(TreeNode node, String prefix, int depth) {
        if (node == null) return;
        printRec(node.right, prefix, depth + 1);
        System.out.println("    ".repeat(depth) + "── " + node.value);
        printRec(node.left, prefix, depth + 1);
    }

    public TreeNode getRoot() { return root; }
}
