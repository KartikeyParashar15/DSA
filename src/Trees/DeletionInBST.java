package Trees;

/**
 * ═══════════════════════════════════════════════════════════════════════════
 * DELETION IN BINARY SEARCH TREE - COMPLETE ALGORITHM EXPLANATION
 * ═══════════════════════════════════════════════════════════════════════════
 * 
 * PROBLEM:
 * Delete a node with value X from a BST while maintaining the BST property:
 * └─ Left subtree values < Parent < Right subtree values
 * 
 * ═══════════════════════════════════════════════════════════════════════════
 * CORE CONCEPT: THREE DELETION CASES
 * ═══════════════════════════════════════════════════════════════════════════
 * 
 * When deleting node X, we have three scenarios:
 * 
 * CASE 1: Node X is a LEAF (no children)
 * ├─ Action: Simply remove it (return null)
 * ├─ Example: Delete 4 from tree
 * │           10
 * │          /  \
 * │         5    15
 * │        / \
 * │       3   7
 * │      /
 * │     4  ← DELETE (leaf node)
 * │
 * └─ Result: Just don't include 4 in parent's reference
 * 
 * CASE 2: Node X has ONE child (left or right)
 * ├─ Action: Replace X with its only child
 * ├─ Example: Delete 5 from tree
 * │           10
 * │          /  \
 * │         5    15
 * │        /
 * │       3  ← DELETE (has only left child)
 * │
 * └─ Result: Connect 10.left directly to 3 (replace 5 with 3)
 * 
 * CASE 3: Node X has TWO children (hardest case)
 * ├─ Action: Replace X with its INORDER SUCCESSOR
 * ├─ Inorder Successor: Smallest value in RIGHT subtree
 * ├─ Why successor? It maintains BST property because:
 * │  ├─ Successor > all values in left subtree
 * │  └─ Successor < all values in right subtree
 * │
 * ├─ Example: Delete 10 from tree
 * │           10         15 (successor from right subtree)
 * │          /  \    →   /  \
 * │         5    15     5    20
 * │        / \   / \   / \   /
 * │       3   7 12  20 3  7 12
 * │
 * └─ Steps:
 *    1. Find successor (smallest in right subtree) = 12
 *    2. Copy successor's value to node (10 → 12)
 *    3. Delete successor from right subtree
 * 
 * ═══════════════════════════════════════════════════════════════════════════
 * ALGORITHM FLOW
 * ═══════════════════════════════════════════════════════════════════════════
 * 
 * deleteNode(node, x):
 *   1. If node is null → value doesn't exist, return null
 *   2. If x < node.value → go LEFT (x is in left subtree)
 *   3. If x > node.value → go RIGHT (x is in right subtree)
 *   4. If x == node.value → FOUND IT! Apply deletion case:
 *      ├─ CASE 1: No left child? → return right child
 *      ├─ CASE 2: No right child? → return left child
 *      └─ CASE 3: Both children exist?
 *         ├─ Find successor in right subtree
 *         ├─ Copy successor's value to current node
 *         ├─ Recursively delete successor from right subtree
 *         └─ Return modified node
 * 
 * ═══════════════════════════════════════════════════════════════════════════
 * TIME & SPACE COMPLEXITY
 * ═══════════════════════════════════════════════════════════════════════════
 * 
 * Time Complexity:
 * ├─ Best/Average Case: O(log n) - Balanced BST
 * │  └─ Each step eliminates one subtree (~height depth)
 * ├─ Worst Case: O(n) - Skewed tree (like linked list)
 * │  └─ Might need to traverse entire tree
 * └─ Successor finding: O(h) where h = height
 * 
 * Space Complexity:
 * ├─ O(h) - Recursion call stack
 * │  └─ h = height of tree
 * ├─ Balanced: O(log n)
 * └─ Skewed: O(n)
 * 
 * ═══════════════════════════════════════════════════════════════════════════
 * KEY INSIGHT: WHY SUCCESSOR?
 * ═══════════════════════════════════════════════════════════════════════════
 * 
 * When node has two children, we could use:
 * ├─ SUCCESSOR (smallest in right subtree) ✓ USED HERE
 * │  └─ Always > all left subtree values
 * │  └─ Always < all right subtree values
 * └─ PREDECESSOR (largest in left subtree)
 *    └─ Also maintains BST property
 * 
 * We choose successor (could be predecessor too):
 * ├─ Successor = rightmost node in right subtree
 * ├─ Smallest value that's still greater than node
 * └─ Guarantees BST property is maintained
 * 
 * ═══════════════════════════════════════════════════════════════════════════
 */
public class DeletionInBST {

    /**
     * HELPER METHOD: Find Inorder Successor
     * 
     * PURPOSE:
     * └─ Find the smallest value in the subtree (leftmost node)
     * 
     * ALGORITHM:
     * ├─ Start from right child of node
     * ├─ Keep going LEFT until we can't (node.left == null)
     * └─ Return that leftmost node (smallest in subtree)
     * 
     * EXAMPLE: Find successor of node 10
     *          10
     *         /  \
     *        5    15  ← Start here (right child)
     *            / \
     *          12   20
     *          /
     *        11
     * 
     *          Successor path: 15 → 12 → 11 (leftmost)
     *          Successor value = 11 (smallest in right subtree)
     * 
     * TIME: O(h) where h = height of right subtree
     * SPACE: O(1) - iterative, no extra space
     * 
     * @param node The node from which to find successor
     * @return Node containing successor value
     */
    public Node getSuccessor(Node node){
        node= node.right;
        while(node != null && node.left != null){
            node = node.left;
        }
        return node;
    }

    /**
     * MAIN METHOD: Delete node with value X from BST
     * 
     * PURPOSE:
     * └─ Remove node from tree while maintaining BST property
     * 
     * ALGORITHM (RECURSIVE):
     * ├─ Base Case: If node is null, value not found → return null
     * ├─ Recursive Case 1: If x < node.value
     * │  ├─ Recursively delete from LEFT subtree
     * │  └─ Update node.left with result (might be new tree structure)
     * ├─ Recursive Case 2: If x > node.value
     * │  ├─ Recursively delete from RIGHT subtree
     * │  └─ Update node.right with result (might be new tree structure)
     * └─ Found Case: If x == node.value
     *    ├─ CASE 1: node.left == null? → Return node.right
     *    │  └─ Node has no left child, promote right child
     *    ├─ CASE 2: node.right == null? → Return node.left
     *    │  └─ Node has no right child, promote left child
     *    └─ CASE 3: Both children exist
     *       ├─ Find successor (smallest in right subtree)
     *       ├─ Copy successor's value to current node
     *       ├─ Delete successor from right subtree (recursively)
     *       └─ Return modified node
     * 
     * ═══════════════════════════════════════════════════════════════════════════
     * STEP-BY-STEP EXECUTION EXAMPLE
     * ═══════════════════════════════════════════════════════════════════════════
     * 
     * Example: Delete 10 from BST (has two children)
     * 
     * INITIAL TREE:
     *           10          ← DELETE THIS
     *          /  \
     *         5    15
     *        / \   / \
     *       3   7 12  20
     * 
     * STEP 1: Find successor in right subtree
     * ├─ Go to node 10's right child (15)
     * ├─ Keep going left: 15 → 12
     * ├─ Can't go left anymore → successor = 12
     * └─ Successor value = 12 (smallest value > 10)
     * 
     * STEP 2: Copy successor's value to current node
     * └─ node.data = 12
     *           12          ← Now contains successor value
     *          /  \
     *         5    15
     *        / \   / \
     *       3   7 12  20  ← OLD 12 STILL HERE (duplicate)
     * 
     * STEP 3: Delete successor from right subtree
     * ├─ Recursively call deleteNode(node.right, 12)
     * ├─ Find 12 in right subtree
     * ├─ 12 has only right child (no left child)
     * ├─ Return node.right (which is null)
     * └─ Remove old 12 from tree
     * 
     * FINAL TREE:
     *           12          ← Promoted from right subtree
     *          /  \
     *         5    15       ← 12 was deleted, gap filled
     *        / \    \
     *       3   7    20
     * 
     * VERIFICATION: BST property maintained?
     * ├─ 5,3,7 all < 12 ✓ (left subtree intact)
     * ├─ 15,20 all > 12 ✓ (right subtree intact)
     * └─ Result: Valid BST ✓
     * 
     * ═══════════════════════════════════════════════════════════════════════════
     * ANOTHER EXAMPLE: Delete 5 (has two children)
     * ═══════════════════════════════════════════════════════════════════════════
     * 
     * INITIAL TREE:
     *           10
     *          /  \
     *         5    15
     *        / \   / \
     *       3   7 12  20
     * 
     * Deleting 5:
     * ├─ Find successor in right subtree (7)
     * ├─ Copy 7 to node 5
     * ├─ Delete 7 from right subtree
     * 
     * RESULT:
     *           10
     *          /  \
     *         7    15      ← 5 replaced with successor 7
     *        /    / \
     *       3   12  20     ← Old 7 position now empty
     * 
     * ═══════════════════════════════════════════════════════════════════════════
     * WHY THIS APPROACH WORKS
     * ═══════════════════════════════════════════════════════════════════════════
     * 
     * Successor Property:
     * ├─ Successor is leftmost node in right subtree
     * ├─ Successor > all nodes in left subtree (stays valid)
     * ├─ Successor < all nodes in right subtree (stays valid)
     * └─ By replacing node with successor, BST property maintained
     * 
     * Successor Deletion:
     * ├─ Successor (leftmost in right subtree) has at most 1 child
     * │  └─ If it had left child, it wouldn't be leftmost!
     * ├─ So successor deletion is always CASE 1 or CASE 2 (never CASE 3)
     * └─ Simple deletion prevents infinite recursion
     * 
     * ═══════════════════════════════════════════════════════════════════════════
     * EDGE CASES
     * ═══════════════════════════════════════════════════════════════════════════
     * 
     * 1. Delete root (any case):
     *    └─ Still works - returns new root subtree
     * 
     * 2. Delete from empty tree:
     *    └─ Return null (base case)
     * 
     * 3. Delete non-existent value:
     *    └─ Tree unchanged, returns original tree structure
     * 
     * 4. Delete from single-node tree:
     *    └─ Return null (tree becomes empty)
     * 
     * 5. Successor has right child:
     *    └─ When deleting successor, Case 1 handles it (return right child)
     * 
     * TIME COMPLEXITY:
     * ├─ Best/Average: O(log n) - balanced tree
     * ├─ Worst: O(n) - skewed tree
     * └─ Successor finding adds O(h) where h = height
     * 
     * SPACE COMPLEXITY:
     * └─ O(h) - recursion depth = tree height
     * 
     * @param node The root of subtree to delete from
     * @param x The value to delete
     * @return The modified subtree (structure may change)
     */
    public Node deleteNode(Node node, int x){
       // BASE CASE: Node is null - value not in tree
       if(node==null) return null;

       // RECURSIVE SEARCH: Navigate to the node to delete
       if(node.data > x){
           // Value is smaller than current node → search LEFT subtree
           node.left = deleteNode(node.left, x);
       } else if (node.data < x) {
           // Value is larger than current node → search RIGHT subtree
           node.right = deleteNode(node.right, x);
       }else{
           // FOUND THE NODE TO DELETE! Apply appropriate case
            
           // CASE 1: No left child (leaf or right child only)
           if(node.left == null) return node.right;
            
           // CASE 2: No right child (left child only)
           if(node.right == null) return node.left;

           // CASE 3: Both children exist (hardest case)
           // Find successor (smallest value in right subtree)
           Node succ = getSuccessor(node);
           // Copy successor's value to current node
           node.data = succ.data;
           // Recursively delete successor from right subtree
           // (successor has at most 1 right child, so deletion is simple)
           node.right = deleteNode(node.right, succ.data);
       }
       return node;
    }
}
