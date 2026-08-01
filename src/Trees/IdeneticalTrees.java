package Trees;

/**
 * Identical Trees (or Same Trees):
 * Check if two binary trees are structurally identical and have the same values.
 * 
 * Approach: Recursive Pre-order DFS Comparison
 * 
 * Algorithm:
 * 1. Base case: If either tree is null
 *    - Return true only if BOTH are null (trees match)
 *    - Return false if only one is null (trees don't match)
 * 2. Recursive case: For non-null nodes
 *    - Check if current node values are equal
 *    - Recursively check if left subtrees are identical
 *    - Recursively check if right subtrees are identical
 *    - ALL three conditions must be true
 * 3. Use short-circuit AND (&&) to stop early if any condition fails
 * 
 * Key Points:
 * - Compares BOTH structure AND values
 * - Nodes must match exactly at same positions
 * - Order: Check value first, then left child, then right child (pre-order)
 * 
 * Time Complexity: O(min(n1, n2)) - visit nodes until first mismatch or end
 * Space Complexity: O(h) - recursion stack (h = min height of both trees)
 * 
 * Example:
 *     Tree 1:     1        Tree 2:     1
 *                / \                  / \
 *               2   3                2   3
 *    Result: TRUE (structurally identical with same values)
 * 
 *     Tree 1:     1        Tree 2:     1
 *                / \                  / \
 *               2   3                3   2
 *    Result: FALSE (structure differs - left/right swapped)
 */
public class IdeneticalTrees {

    /**
     * Check if two trees are identical (same structure and values)
     * 
     * @param n1 root node of first tree
     * @param n2 root node of second tree
     * @return true if trees are identical, false otherwise
     */
    public boolean isSameTree(Node n1, Node n2){
        if(n1==null || n2 == null){
            return (n1==n2);
        }
        return (n1.data == n2.data) &&
                isSameTree(n1.left, n2.left)
                && isSameTree(n1.right, n2.right);
    }
}
