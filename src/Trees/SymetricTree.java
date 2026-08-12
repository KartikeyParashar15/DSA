package Trees;

/**
 * Symmetric Tree (or Mirror Tree):
 * Check if a binary tree is symmetric about its vertical axis.
 * A symmetric tree is its own mirror image.
 * 
 * Core Concept:
 * - A tree is symmetric if it looks the same when mirrored vertically
 * - The left subtree should be a mirror of the right subtree
 * - For two subtrees to be mirrors:
 *   1. Their root values must be equal
 *   2. Left child of node1 = Right child of node2 (mirror)
 *   3. Right child of node1 = Left child of node2 (mirror)
 * 
 * Visual Example:
 *        1                1                1
 *       / \              / \              / \
 *      2   2      vs    2   3      vs    2   2
 *     / \  / \         / \  / \         / \ / \
 *    3  4 4  3        3  4 5  6        3  4 4  3
 *
 *   Symmetric✓      Not Symmetric✗   Symmetric✓
 * 
 * Approach: Recursive Comparison with Mirror Logic
 * 
 * Algorithm:
 * Step 1: Compare two nodes (left subtree vs right subtree)
 *         - Start with root.left and root.right
 * 
 * Step 2: Base case - handle null nodes
 *         if(both null) → symmetric (both empty)
 *         if(one null) → not symmetric (structure differs)
 *         if(both null) → special handling (see bug note)
 * 
 * Step 3: Compare node values
 *         if(left.data != right.data) → Not symmetric
 * 
 * Step 4: Recursive comparison with MIRROR pattern
 *         - Compare left's LEFT child with right's RIGHT child
 *         - Compare left's RIGHT child with right's LEFT child
 *         This is the KEY to mirror validation
 * 
 * Step 5: Combine results with AND
 *         Both conditions must be true for symmetry
 * 
 * Why Mirror Pattern?
 * ┌────────────────────────────────────────────────────┐
 * │ Non-mirror (normal comparison):                    │
 * │   Node1.left  vs Node2.left   ← Same side         │
 * │                                                    │
 * │ Mirror (symmetric comparison):                    │
 * │   Node1.left  vs Node2.right  ← Opposite sides   │
 * │   Node1.right vs Node2.left   ← Opposite sides   │
 * └────────────────────────────────────────────────────┘
 * 
 * Time Complexity: O(n) - visit each node once
 * Space Complexity: O(h) - recursion stack (h = height)
 * 
 * Example Usage:
 * For tree to call this, use: isSymmetry(root.left, root.right)
 * 
 * IMPORTANT BUG NOTE:
 * Current implementation has a bug on line 7:
 * if(left==null || right==null){
 *     return false;  ← WRONG! Should return (left==right)
 * }
 * 
 * Should be:
 * if(left==null || right==null){
 *     return (left == right);  // both null = true, one null = false
 * }
 * 
 * Current code fails when:
 * - Both nodes are null (should return true, returns false)
 * - Testing trees with missing nodes at deeper levels
 */
public class SymetricTree {

    /**
     * Check if two subtrees are mirrors of each other
     * Used to validate if a tree is symmetric
     * 
     * @param left node from left subtree
     * @param right node from right subtree
     * @return true if subtrees are mirror images, false otherwise
     */
    public boolean isSymmetry(Node left, Node right){
        // Base case: Check if either node is null
        // Both null = symmetric, one null = not symmetric
        if(left==null || right==null){
            return (left == right);
        }
        
        // Check if node values match
        // If current nodes have different values, they can't be mirrors
        if(left.data != right.data) return false;
        
        // CRITICAL: Mirror pattern comparison
        // For two subtrees to be mirrors:
        // 1. left's LEFT child must match right's RIGHT child
        // 2. left's RIGHT child must match right's LEFT child
        // This is opposite of normal comparison (which would be left→left, right→right)
        return isSymmetry(left.left, right.right)      // Compare opposite sides
                && isSymmetry(left.right, right.left);  // Compare opposite sides
    }
}
