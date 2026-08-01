package Trees;

/**
 * Maximum Path Sum in Binary Tree:
 * Find the maximum sum of any path in the tree. A path can:
 * - Start and end at any nodes (not necessarily root or leaf)
 * - Go through a parent node connecting two subtrees
 * 
 * Approach: Post-order DFS with Max Path Tracking
 * 
 * Algorithm:
 * 1. Use post-order traversal to process all nodes
 * 2. For each node, recursively find max path sum in left and right subtrees
 * 3. Calculate max path passing through current node: leftSum + rightSum + node.data
 *    (this represents a path that goes down left subtree, through node, down right subtree)
 * 4. Update global maximum if this path sum is larger
 * 5. Return max path sum that starts at current node and extends downward:
 *    node.data + max(leftSum, rightSum)
 *    (can only extend in one direction to parent)
 * 
 * Key Insight: 
 * - Max path through a node = leftSum + rightSum + node.data
 * - Max path extending to parent = node.data + max(leftSum, rightSum)
 * 
 * Time Complexity: O(n) - visit each node once
 * Space Complexity: O(h) - recursion stack (h = height)
 */
public class MaximumPathSum {

    /**
     * Helper method to find maximum path sum using DFS
     * 
     * @param node current node
     * @param max reference to track maximum sum found
     * @return max sum of path extending downward from this node
     */
    public int maxSum(Node node, int max){

        if(node == null){
            return 0;
        }
        int leftSum = maxSum(node.left, max);
        int rightSum = maxSum(node.right, max);
        
        // 1. Find max sum PASSING THROUGH this node (both directions)
        //    This might be the maximum path in the entire tree
        max = Math.max(max, (leftSum + rightSum + node.data));
        
        // 2. Return max sum that extends TO PARENT (only one direction)
        //    Parent can only take one path upward (left OR right, not both)
        return node.data + Math.max(leftSum, rightSum);

    }

    /**
     * Public wrapper to find maximum path sum in the tree
     * 
     * @param node root node of tree
     * @return maximum sum of any path in tree
     */
    public int maximumSum(Node node){
        int max = 0;
        max = maxSum(node, max);
        return max;
    }
}
