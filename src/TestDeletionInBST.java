import Trees.*;

public class TestDeletionInBST {
    
    static void printInorder(Node node) {
        if (node == null) return;
        printInorder(node.left);
        System.out.print(node.data + " ");
        printInorder(node.right);
    }
    
    static void printTree(Node node, String indent, String label) {
        if (node == null) {
            System.out.println(indent + label + " (empty)");
            return;
        }
        System.out.println(indent + label);
        if (node.left != null || node.right != null) {
            if (node.left != null) {
                printTree(node.left, indent + "  ", "L: " + node.left.data);
            }
            if (node.right != null) {
                printTree(node.right, indent + "  ", "R: " + node.right.data);
            }
        }
    }
    
    public static void main(String[] args) {
        DeletionInBST bst = new DeletionInBST();
        
        System.out.println("═══════════════════════════════════════════════════════════════════════════");
        System.out.println("BST DELETION - COMPREHENSIVE EXAMPLES");
        System.out.println("═══════════════════════════════════════════════════════════════════════════\n");
        
        // ═══════════════════════════════════════════════════════════════════════════
        // CASE 1: DELETE A LEAF NODE
        // ═══════════════════════════════════════════════════════════════════════════
        System.out.println("\n\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║ CASE 1: DELETE LEAF NODE (Node with NO children)                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝\n");
        
        Node root1 = new Node(10);
        root1.left = new Node(5);
        root1.right = new Node(15);
        root1.left.left = new Node(3);
        root1.left.right = new Node(7);
        root1.right.left = new Node(12);
        root1.right.right = new Node(20);
        
        System.out.println("INITIAL TREE:");
        System.out.println("           10");
        System.out.println("          /  \\");
        System.out.println("         5    15");
        System.out.println("        / \\   / \\");
        System.out.println("       3   7 12  20");
        System.out.println("\nInorder traversal: ");
        printInorder(root1);
        System.out.println();
        
        System.out.println("\n❌ DELETING: 3 (LEAF NODE)");
        root1 = bst.deleteNode(root1, 3);
        
        System.out.println("\nRESULT TREE:");
        System.out.println("           10");
        System.out.println("          /  \\");
        System.out.println("         5    15");
        System.out.println("          \\   / \\");
        System.out.println("           7 12  20");
        System.out.println("\nInorder traversal: ");
        printInorder(root1);
        System.out.println("\n✓ Leaf node simply removed!");
        
        
        // ═══════════════════════════════════════════════════════════════════════════
        // CASE 2: DELETE NODE WITH ONE CHILD
        // ═══════════════════════════════════════════════════════════════════════════
        System.out.println("\n\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║ CASE 2: DELETE NODE WITH ONE CHILD                                    ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝\n");
        
        Node root2 = new Node(10);
        root2.left = new Node(5);
        root2.right = new Node(15);
        root2.left.left = new Node(3);
        root2.left.right = new Node(7);
        root2.right.left = new Node(12);
        root2.right.right = new Node(20);
        
        System.out.println("INITIAL TREE:");
        System.out.println("           10");
        System.out.println("          /  \\");
        System.out.println("         5    15");
        System.out.println("        / \\   / \\");
        System.out.println("       3   7 12  20");
        System.out.println("\nInorder traversal: ");
        printInorder(root2);
        System.out.println();
        
        System.out.println("\n❌ DELETING: 5 (Has ONE child: 7 has right child only)");
        System.out.println("   (Actually, 5 has TWO children, let's use 15 with one child instead)");
        
        System.out.println("\n❌ DELETING: 15 (Has ONE child on right: 20)");
        System.out.println("   Current: 15 has children 12 and 20");
        System.out.println("   Let's modify tree first for better example...");
        
        // Better example for Case 2
        Node root2b = new Node(10);
        root2b.left = new Node(5);
        root2b.right = new Node(15);
        root2b.left.left = new Node(3);
        root2b.left.right = new Node(7);
        root2b.right.right = new Node(20);  // Only right child, no 12
        
        System.out.println("\n\nMODIFIED INITIAL TREE (for Case 2 demo):");
        System.out.println("           10");
        System.out.println("          /  \\");
        System.out.println("         5    15");
        System.out.println("        / \\     \\");
        System.out.println("       3   7    20");
        System.out.println("\nInorder traversal: ");
        printInorder(root2b);
        System.out.println();
        
        System.out.println("\n❌ DELETING: 15 (Has ONLY RIGHT child)");
        root2b = bst.deleteNode(root2b, 15);
        
        System.out.println("\nRESULT TREE:");
        System.out.println("           10");
        System.out.println("          /  \\");
        System.out.println("         5    20  ← 15 replaced by its only child");
        System.out.println("        / \\");
        System.out.println("       3   7");
        System.out.println("\nInorder traversal: ");
        printInorder(root2b);
        System.out.println("\n✓ Node with one child replaced by that child!");
        
        
        // ═══════════════════════════════════════════════════════════════════════════
        // CASE 3: DELETE NODE WITH TWO CHILDREN (Most Complex)
        // ═══════════════════════════════════════════════════════════════════════════
        System.out.println("\n\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║ CASE 3: DELETE NODE WITH TWO CHILDREN (Most Complex)                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝\n");
        
        Node root3 = new Node(10);
        root3.left = new Node(5);
        root3.right = new Node(15);
        root3.left.left = new Node(3);
        root3.left.right = new Node(7);
        root3.right.left = new Node(12);
        root3.right.right = new Node(20);
        
        System.out.println("INITIAL TREE:");
        System.out.println("           10        ← DELETE THIS (has both children)");
        System.out.println("          /  \\");
        System.out.println("         5    15");
        System.out.println("        / \\   / \\");
        System.out.println("       3   7 12  20");
        System.out.println("\nInorder traversal: ");
        printInorder(root3);
        System.out.println();
        
        System.out.println("\n\nSTEP 1: Find successor in RIGHT subtree");
        System.out.println("├─ Go to right child (15)");
        System.out.println("├─ Keep going LEFT: 15 → 12");
        System.out.println("├─ No more left → FOUND SUCCESSOR = 12");
        System.out.println("└─ Successor is smallest value > 10\n");
        
        System.out.println("STEP 2: Copy successor value to node");
        System.out.println("├─ Before: node.data = 10");
        System.out.println("└─ After: node.data = 12\n");
        
        System.out.println("STEP 3: Delete successor (12) from right subtree");
        System.out.println("├─ Recursively delete 12 from subtree rooted at 15");
        System.out.println("└─ 12 is found and deleted (it was a leaf)\n");
        
        System.out.println("❌ DELETING: 10 (Has TWO children)");
        root3 = bst.deleteNode(root3, 10);
        
        System.out.println("\nRESULT TREE:");
        System.out.println("           12        ← 10 replaced by successor 12");
        System.out.println("          /  \\");
        System.out.println("         5    15");
        System.out.println("        / \\    \\");
        System.out.println("       3   7   20     ← Old 12 removed");
        System.out.println("\nInorder traversal: ");
        printInorder(root3);
        System.out.println("\n✓ Node with two children replaced by successor!");
        System.out.println("✓ BST property maintained: 5,3,7 < 12 < 15,20");
        
        
        // ═══════════════════════════════════════════════════════════════════════════
        // BONUS: Delete root with two children (second example)
        // ═══════════════════════════════════════════════════════════════════════════
        System.out.println("\n\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║ BONUS CASE: DELETE NODE WITH TWO CHILDREN (Root example)               ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝\n");
        
        Node root4 = new Node(50);
        root4.left = new Node(30);
        root4.right = new Node(70);
        root4.left.left = new Node(20);
        root4.left.right = new Node(40);
        root4.right.left = new Node(60);
        root4.right.right = new Node(80);
        root4.right.left.left = new Node(55);
        
        System.out.println("INITIAL TREE:");
        System.out.println("           50");
        System.out.println("          /  \\");
        System.out.println("        30    70");
        System.out.println("       / \\   / \\");
        System.out.println("      20 40 60  80");
        System.out.println("           /");
        System.out.println("          55");
        System.out.println("\nInorder traversal: ");
        printInorder(root4);
        System.out.println();
        
        System.out.println("\n❌ DELETING: 50 (ROOT with two children)");
        System.out.println("Finding successor:");
        System.out.println("├─ Go right: 70");
        System.out.println("├─ Go left: 60");
        System.out.println("├─ Go left: 55");
        System.out.println("├─ No more left → Successor = 55");
        System.out.println("└─ Copy 55 to root, delete 55 from right subtree\n");
        
        root4 = bst.deleteNode(root4, 50);
        
        System.out.println("RESULT TREE:");
        System.out.println("           55        ← Root replaced by successor");
        System.out.println("          /  \\");
        System.out.println("        30    70");
        System.out.println("       / \\   / \\");
        System.out.println("      20 40 60  80  ← 55 removed, 60's left child gone");
        System.out.println("\nInorder traversal: ");
        printInorder(root4);
        System.out.println("\n✓ Successor found and promoted successfully!");
        
        
        // ═══════════════════════════════════════════════════════════════════════════
        // COMPLEXITY ANALYSIS
        // ═══════════════════════════════════════════════════════════════════════════
        System.out.println("\n\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║ TIME & SPACE COMPLEXITY                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println("\nTIME COMPLEXITY:");
        System.out.println("├─ Balanced BST: O(log n)");
        System.out.println("│  └─ Each comparison eliminates half the tree");
        System.out.println("├─ Skewed BST: O(n)");
        System.out.println("│  └─ Worst case: tree is like linked list");
        System.out.println("└─ Successor finding: O(h) where h = tree height");
        System.out.println("\nSPACE COMPLEXITY:");
        System.out.println("└─ O(h) for recursion call stack");
        System.out.println("   ├─ Balanced: O(log n)");
        System.out.println("   └─ Skewed: O(n)");
        
        System.out.println("\n═══════════════════════════════════════════════════════════════════════════");
    }
}
