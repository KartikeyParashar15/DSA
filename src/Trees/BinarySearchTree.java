package Trees;

/**
 * Binary Search Tree (BST) - Search Operation:
 * Search for a specific value in a Binary Search Tree efficiently.
 * 
 * Core Concept - BST Property:
 * For every node in the tree:
 * ├─ All values in LEFT subtree < node.value
 * ├─ All values in RIGHT subtree > node.value
 * └─ This property enables efficient searching
 * 
 * Visual Example:
 *        10 (root)
 *       /  \
 *      5    15
 *     / \   / \
 *    3   7 12  20
 * 
 * BST Property: Left < Parent < Right
 * ├─ 3, 5, 7 are all < 10
 * ├─ 12, 15, 20 are all > 10
 * └─ Can eliminate half the tree with each comparison!
 * 
 * Approach: Iterative Binary Search on Tree Structure
 * 
 * Algorithm:
 * Step 1: Start at root node
 *         current = root
 * 
 * Step 2: Loop while node exists and value not found
 *         while(node != null && node.data != val)
 *         Continue searching if:
 *         - Node is not null (still in tree)
 *         - Current node's value is not the target
 * 
 * Step 3: Compare target value with current node
 *         if(val < node.data)
 *         {
 *             // Target is smaller
 *             // Go LEFT (all smaller values are there)
 *             node = node.left
 *         }
 *         else
 *         {
 *             // Target is larger (val > node.data)
 *             // Go RIGHT (all larger values are there)
 *             node = node.right
 *         }
 * 
 * Step 4: Return result
 *         When loop ends:
 *         ├─ If node != null → FOUND! (node.data == val)
 *         ├─ If node == null → NOT FOUND (fell off tree)
 *         └─ Return node (null or the found node)
 * 
 * Why Binary Search on Tree?
 * ┌─────────────────────────────────────────────────┐
 * │ Each comparison eliminates half the tree        │
 * │                                                 │
 * │ Example: Search for 7 in tree above            │
 * │ ├─ Compare 7 < 10? YES → go LEFT              │
 * │ ├─ Compare 7 > 5? YES → go RIGHT              │
 * │ └─ Found 7! (2 comparisons instead of 7)       │
 * │                                                 │
 * │ Like binary search on sorted array, but        │
 * │ the tree structure maintains the order!        │
 * └─────────────────────────────────────────────────┘
 * 
 * Time Complexity:
 * - Best case: O(1) - found at root
 * - Average case: O(log n) - balanced BST
 * - Worst case: O(n) - skewed tree (like linked list)
 * 
 * Space Complexity: O(1) - only one pointer, no recursion
 * 
 * Example Trace 1: Search for 7
 * Tree:
 *        10
 *       /  \
 *      5    15
 *     / \
 *    3   7
 * 
 * EXECUTION:
 * ─────────
 * 
 * node = 10, val = 7
 * ├─ Is 10 == 7? NO
 * ├─ Is 7 < 10? YES
 * └─ node = node.left = 5
 * 
 * node = 5, val = 7
 * ├─ Is 5 == 7? NO
 * ├─ Is 7 < 5? NO
 * └─ node = node.right = 7
 * 
 * node = 7, val = 7
 * ├─ Is 7 == 7? YES
 * └─ Exit loop! Found!
 * 
 * Return: node (points to 7)
 * RESULT: Found ✓
 * 
 * Example Trace 2: Search for 12
 * Tree:
 *        10
 *       /  \
 *      5    15
 *          /  \
 *        12    20
 * 
 * EXECUTION:
 * ─────────
 * 
 * node = 10, val = 12
 * ├─ Is 10 == 12? NO
 * ├─ Is 12 < 10? NO
 * └─ node = node.right = 15
 * 
 * node = 15, val = 12
 * ├─ Is 15 == 12? NO
 * ├─ Is 12 < 15? YES
 * └─ node = node.left = 12
 * 
 * node = 12, val = 12
 * ├─ Is 12 == 12? YES
 * └─ Exit loop! Found!
 * 
 * Return: node (points to 12)
 * RESULT: Found ✓
 * 
 * Example Trace 3: Search for 8 (NOT in tree)
 * Tree:
 *        10
 *       /  \
 *      5    15
 *     / \
 *    3   7
 * 
 * EXECUTION:
 * ─────────
 * 
 * node = 10, val = 8
 * ├─ Is 10 == 8? NO
 * ├─ Is 8 < 10? YES
 * └─ node = node.left = 5
 * 
 * node = 5, val = 8
 * ├─ Is 5 == 8? NO
 * ├─ Is 8 < 5? NO
 * └─ node = node.right = 7
 * 
 * node = 7, val = 8
 * ├─ Is 7 == 8? NO
 * ├─ Is 8 < 7? NO
 * └─ node = node.right = null (no right child)
 * 
 * node = null
 * ├─ node == null? YES
 * └─ Exit loop! Not found!
 * 
 * Return: null
 * RESULT: Not Found ✓
 * 
 * Key Properties Used:
 * - If target < current → must be in LEFT subtree
 * - If target > current → must be in RIGHT subtree
 * - If target == current → FOUND!
 * - If we reach null → NOT FOUND (looked everywhere)
 * 
 * Iterative vs Recursive:
 * ┌─────────────────────────────┐
 * │ ITERATIVE (This code):      │
 * │ - Space: O(1)               │
 * │ - Simpler to understand     │
 * │ - No recursion overhead     │
 * │ - Better for large trees    │
 * │                             │
 * │ RECURSIVE:                  │
 * │ - Space: O(log n) stack     │
 * │ - More elegant              │
 * │ - Easier to implement       │
 * │ - Risk of stack overflow    │
 * └─────────────────────────────┘
 */
public class BinarySearchTree {

    /**
     * Search for a value in Binary Search Tree
     * Uses iterative binary search leveraging BST property
     * 
     * @param node root node of BST
     * @param val value to search for
     * @return node containing the value, or null if not found
     */
    public int bst(Node node, int val){
        // Continue searching while:
        // 1. node is not null (haven't fallen off tree)
        // 2. node.data is not the target value
        while(node != null && node.data != val){
            // Compare target with current node
            if(val < node.data){
                // Target is smaller than current node
                // By BST property: all smaller values are in LEFT subtree
                // Go LEFT
                node = node.left;
            }
            else{
                // Target is larger than current node (val > node.data)
                // By BST property: all larger values are in RIGHT subtree
                // Go RIGHT
                node = node.right;
            }
        }
        // Return result:
        // - If node != null: found the value (node.data == val)
        // - If node == null: value not in tree (we fell off)
        return node != null ? node.data : -1;  // Return -1 if not found
    }
}
