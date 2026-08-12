package Trees;

/**
 * Lowest Common Ancestor (LCA) of Two Nodes:
 * Find the lowest (deepest) node that is an ancestor of both p and q in a binary tree.
 * 
 * Core Concept:
 * - LCA is the deepest node that has both p and q as descendants
 * - A node is its own ancestor
 * - If one node is ancestor of other, that node is the LCA
 * 
 * Visual Examples:
 *        1                  1                  1
 *       / \                / \                / \
 *      2   3              2   3              2   3
 *     / \                / \                / \
 *    4   5              4   5              4   5
 * 
 * LCA(4,5)=2    LCA(4,3)=1    LCA(4,2)=2
 * Both in left   One left,    One is ancestor
 *                One right    of other
 * 
 * Approach: Post-Order DFS with Node Discovery
 * 
 * Algorithm:
 * Step 1: Base case - null or node found
 *         if(root == null || root == p || root == q)
 *             return root
 *         Stop recursion when target found or at end
 * 
 * Step 2: Recursively search left and right subtrees
 *         Node left = common(root.left, q, p)
 *         Node right = common(root.right, q, p)
 *         This is post-order: process children before parent
 * 
 * Step 3: Analyze results from left and right subtrees
 *         Three cases emerge:
 * 
 *         CASE 1: Both p and q found in LEFT subtree
 *                 left != null, right == null
 *                 → LCA is somewhere in left subtree
 *                 → Return left
 * 
 *         CASE 2: Both p and q found in RIGHT subtree
 *                 left == null, right != null
 *                 → LCA is somewhere in right subtree
 *                 → Return right
 * 
 *         CASE 3: p found in LEFT, q found in RIGHT (or vice versa)
 *                 left != null, right != null
 *                 → Both subtrees contain one node each
 *                 → Current root is LCA!
 *                 → Return root
 * 
 * Step 4: If neither subtree has result
 *         left == null, right == null
 *         → Neither p nor q in this subtree
 *         → Return null
 * 
 * Why Post-Order Works:
 * ┌─────────────────────────────────────────────────────┐
 * │ We must check if BOTH p and q are in subtrees      │
 * │ before deciding if current node is LCA             │
 * │                                                    │
 * │ Post-order (children first) lets us know:          │
 * │ - What's in left subtree (left != null means found)│
 * │ - What's in right subtree (right != null means found)
 * │ - Then decide if current node is LCA              │
 * └─────────────────────────────────────────────────────┘
 * 
 * Time Complexity: O(n) - visit each node once
 * Space Complexity: O(h) - recursion stack (h = height)
 * 
 * Example Trace:
 *        1
 *       / \
 *      2   3
 *     / \
 *    4   5
 * 
 * Finding LCA(4, 5):
 * 
 * Call: common(1, 4, 5)
 *  └─ Recurse left: common(2, 4, 5)
 *     ├─ Recurse left: common(4, 4, 5)
 *     │  └─ 4 == 4? YES → return 4
 *     ├─ Recurse right: common(5, 4, 5)
 *     │  └─ 5 == 5? YES → return 5
 *     ├─ left=4, right=5 → CASE 3!
 *     └─ return 2 (current node, since both subtrees have results)
 *  ├─ left = 2 (LCA found in left subtree)
 *  ├─ Recurse right: common(3, 4, 5)
 *  │  └─ Neither 4 nor 5 found → return 3? NO! This is wrong...
 * 
 * Actually, with pruning (checking if root == p || root == q):
 * When we find node 4, we stop there and return 4
 * When we find node 5, we stop there and return 5
 * At node 2: left=4, right=5 → both not null → return 2 (node 2 is LCA)
 * 
 * RESULT: LCA(4, 5) = 2 ✓
 */
public class LowestCommonAncestor {

    /**
     * Find the Lowest Common Ancestor of two nodes p and q
     * 
     * @param root root node of tree
     * @param q first target node
     * @param p second target node
     * @return LCA node of p and q, or null if not found
     */
    public Node common(Node root, Node q, Node p){
        // Base case: Stop at null or when target node found
        // Return root for further analysis up the tree
        if(root == null || p == null || q == null){
            return root;
        }
        
        // Step 1: Post-order traversal - search left subtree first
        // Captures result: either LCA or one of the target nodes
        Node left = common(root.left, q, p);
        
        // Step 2: Post-order traversal - search right subtree
        Node right = common(root.right, q, p);

        // Step 3: Analyze results and determine LCA
        // Case 1: Both nodes in LEFT subtree
        if(left == null){
            // Right subtree has the result (or both are in right)
            return right;
        } 
        // Case 2: Both nodes in RIGHT subtree
        else if (right == null) {
            // Left subtree has the result
            return left;
        }
        // Case 3: Nodes in DIFFERENT subtrees
        else{
            // p in left, q in right (or vice versa)
            // Current node is LCA!
            return root;
        }
    }
}
