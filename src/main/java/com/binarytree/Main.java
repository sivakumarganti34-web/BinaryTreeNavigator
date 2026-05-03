package com.binarytree;

import java.util.List;
import java.util.Scanner;

/**
 * Interactive CLI for exploring the Binary Tree Navigator.
 */
public class Main {

    private static final BinaryTree tree = new BinaryTree();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();

        // Seed the tree with some initial values
        int[] seeds = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45};
        System.out.print("Seeding tree with values: ");
        for (int v : seeds) {
            tree.insert(v);
            System.out.print(v + " ");
        }
        System.out.println("\n");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1"  -> handleInsert();
                case "2"  -> handleSearch();
                case "3"  -> handleDelete();
                case "4"  -> handleInOrder();
                case "5"  -> handlePreOrder();
                case "6"  -> handlePostOrder();
                case "7"  -> handleLevelOrder();
                case "8"  -> handleHeight();
                case "9"  -> handleNodeCount();
                case "10" -> handleDepth();
                case "11" -> handlePath();
                case "12" -> handleLCA();
                case "13" -> handlePrintTree();
                case "0"  -> { running = false; System.out.println("Goodbye! 👋"); }
                default   -> System.out.println("❌ Invalid option. Please try again.");
            }
            System.out.println();
        }
        sc.close();
    }

    // ─── Menu ───────────────────────────────────────────

    private static void printBanner() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    Binary Tree Navigator — Java      ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("─────────── MENU ───────────");
        System.out.println(" 1  Insert node");
        System.out.println(" 2  Search node");
        System.out.println(" 3  Delete node");
        System.out.println(" 4  In-Order traversal    (L→Root→R)");
        System.out.println(" 5  Pre-Order traversal   (Root→L→R)");
        System.out.println(" 6  Post-Order traversal  (L→R→Root)");
        System.out.println(" 7  Level-Order traversal (BFS)");
        System.out.println(" 8  Tree height");
        System.out.println(" 9  Node count");
        System.out.println("10  Depth of a node");
        System.out.println("11  Path from root to node");
        System.out.println("12  Lowest Common Ancestor");
        System.out.println("13  Print tree (visual)");
        System.out.println(" 0  Exit");
        System.out.print("Choose: ");
    }

    // ─── Handlers ───────────────────────────────────────

    private static void handleInsert() {
        System.out.print("Enter value to insert: ");
        int val = readInt();
        tree.insert(val);
        System.out.println("✅ Inserted " + val);
    }

    private static void handleSearch() {
        System.out.print("Enter value to search: ");
        int val = readInt();
        System.out.println(tree.search(val)
                ? "✅ Found " + val + " in the tree."
                : "❌ " + val + " not found.");
    }

    private static void handleDelete() {
        System.out.print("Enter value to delete: ");
        int val = readInt();
        if (!tree.search(val)) {
            System.out.println("❌ " + val + " not found in the tree.");
            return;
        }
        tree.delete(val);
        System.out.println("✅ Deleted " + val);
    }

    private static void handleInOrder() {
        System.out.println("In-Order:   " + tree.inOrder());
    }

    private static void handlePreOrder() {
        System.out.println("Pre-Order:  " + tree.preOrder());
    }

    private static void handlePostOrder() {
        System.out.println("Post-Order: " + tree.postOrder());
    }

    private static void handleLevelOrder() {
        List<List<Integer>> levels = tree.levelOrder();
        System.out.println("Level-Order (BFS):");
        for (int i = 0; i < levels.size(); i++) {
            System.out.printf("  Level %2d: %s%n", i, levels.get(i));
        }
    }

    private static void handleHeight() {
        System.out.println("Tree height: " + tree.height());
    }

    private static void handleNodeCount() {
        System.out.println("Total nodes: " + tree.nodeCount());
    }

    private static void handleDepth() {
        System.out.print("Enter node value: ");
        int val = readInt();
        int depth = tree.depth(val);
        if (depth == -1) System.out.println("❌ Node " + val + " not found.");
        else System.out.println("Depth of " + val + ": " + depth);
    }

    private static void handlePath() {
        System.out.print("Enter target node value: ");
        int val = readInt();
        List<Integer> path = tree.pathToNode(val);
        if (path.isEmpty()) System.out.println("❌ Node " + val + " not found.");
        else System.out.println("Path to " + val + ": " + path);
    }

    private static void handleLCA() {
        System.out.print("Enter first node value: ");
        int a = readInt();
        System.out.print("Enter second node value: ");
        int b = readInt();
        int lca = tree.lowestCommonAncestor(a, b);
        if (lca == -1) System.out.println("❌ One or both nodes not found.");
        else System.out.println("LCA(" + a + ", " + b + ") = " + lca);
    }

    private static void handlePrintTree() {
        System.out.println("Tree structure (rotated 90°, right branch on top):");
        tree.printTree();
    }

    // ─── Utility ────────────────────────────────────────

    private static int readInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Defaulting to 0.");
            return 0;
        }
    }
}
