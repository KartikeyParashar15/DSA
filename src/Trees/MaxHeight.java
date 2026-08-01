package Trees;

public class MaxHeight {

    /*
    * APPROACH: Recursive Post-Order Traversal
    * 
    * PROBLEM: Find the maximum height (or depth) of a binary tree
    * Height = longest path from node to leaf (or number of edges in longest path)
    * 
    * STRATEGY: Divide and Conquer
    * - Base case: Empty tree (null node) has height 0
    * - Recursive case: Height of any node = 1 + max(height of left, height of right)
    *   This ensures we take the path through the taller subtree
    * 
    * HOW IT WORKS:
    * 1. If current node is null → return 0 (empty subtree)
    * 2. Recursively find max height of left subtree (lh)
    * 3. Recursively find max height of right subtree (rh)
    * 4. Current node's height = 1 + max(lh, rh)
    *    The 1 represents the edge from current to its taller child
    *    max(lh, rh) ensures we pick the longer path
    * 
    * EXAMPLE TREE:
    *       1
    *      / \
    *     2   3
    *    /
    *   4
    * - maxHeight(4) = 1 + max(0, 0) = 1
    * - maxHeight(2) = 1 + max(1, 0) = 2
    * - maxHeight(3) = 1 + max(0, 0) = 1
    * - maxHeight(1) = 1 + max(2, 1) = 3
    * 
    * TIME: O(n) - visit each node once
    * SPACE: O(h) - recursion call stack depth equals tree height
    */
    
    public int maxHeight(Node node){
        if(node == null){
            return 0; // Base case: empty tree has height 0
        }

        // Recursively get max height of left subtree
        int lh = maxHeight(node.left);
         
        // Recursively get max height of right subtree
        int rh = maxHeight(node.right);

        // Current node's height = 1 (current level) + max of both subtrees
        return 1 + Math.max(lh, rh);
    }
}
