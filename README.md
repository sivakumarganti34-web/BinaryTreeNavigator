# 🌳 Binary Tree Navigator — Java

A fully-featured **Binary Search Tree (BST)** implementation in Java with an interactive CLI, comprehensive navigation algorithms, and JUnit 5 test coverage.

![Java CI](https://github.com/<YOUR_USERNAME>/BinaryTreeNavigator/actions/workflows/ci.yml/badge.svg)

---

## ✨ Features

| Category | Operations |
|---|---|
| **Modification** | Insert, Delete |
| **Search** | Search, Depth of node, Path from root |
| **Traversals** | In-Order, Pre-Order, Post-Order, Level-Order (BFS) |
| **Tree Info** | Height, Node count, Lowest Common Ancestor |
| **Visualization** | ASCII sideways tree print |

---

## 🏗️ Project Structure

```
BinaryTreeNavigator/
├── src/
│   ├── main/java/com/binarytree/
│   │   ├── TreeNode.java       # Node data structure
│   │   ├── BinaryTree.java     # Core BST with all algorithms
│   │   └── Main.java           # Interactive CLI
│   └── test/java/com/binarytree/
│       └── BinaryTreeTest.java # JUnit 5 test suite (30+ tests)
├── .github/workflows/
│   └── ci.yml                  # GitHub Actions CI/CD
├── pom.xml                     # Maven build file
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites
- **Java 17+**
- **Maven 3.8+**

### Build & Run

```bash
# Clone the repository
git clone https://github.com/<YOUR_USERNAME>/BinaryTreeNavigator.git
cd BinaryTreeNavigator

# Compile and package
mvn package -DskipTests

# Run the interactive CLI
java -jar target/BinaryTreeNavigator.jar
```

### Run Tests

```bash
mvn test
```

---

## 🖥️ CLI Demo

```
╔══════════════════════════════════════╗
║    Binary Tree Navigator — Java      ║
╚══════════════════════════════════════╝

Seeding tree with values: 50 30 70 20 40 60 80 10 25 35 45

─────────── MENU ───────────
 1  Insert node
 2  Search node
 3  Delete node
 4  In-Order traversal    (L→Root→R)
 5  Pre-Order traversal   (Root→L→R)
 6  Post-Order traversal  (L→R→Root)
 7  Level-Order traversal (BFS)
 8  Tree height
 9  Node count
10  Depth of a node
11  Path from root to node
12  Lowest Common Ancestor
13  Print tree (visual)
 0  Exit
```

### Sample Tree (Visual Print)

```
        ── 80
    ── 70
        ── 60
── 50
            ── 45
        ── 40
            ── 35
    ── 30
            ── 25
        ── 20
            ── 10
```

---

## 📐 Algorithm Complexity

| Operation | Time | Space |
|---|---|---|
| Insert | O(h) | O(h) |
| Search | O(h) | O(h) |
| Delete | O(h) | O(h) |
| In/Pre/Post-Order | O(n) | O(h) |
| Level-Order (BFS) | O(n) | O(n) |
| Height | O(n) | O(h) |
| Path to Node | O(n) | O(n) |
| Lowest Common Ancestor | O(n) | O(h) |

> `h` = tree height (O(log n) balanced, O(n) worst case); `n` = number of nodes

---

## 🧪 Test Coverage

The JUnit 5 test suite covers:
- Insert (including duplicate handling)
- Search (existing and missing nodes)
- Delete (leaf, one child, two children, root)
- All four traversals
- Height, node count, depth
- Path finding (existing and missing targets)
- LCA (normal cases and missing nodes)
- Empty tree edge cases

---

## 📄 License

MIT License — feel free to use and modify.
