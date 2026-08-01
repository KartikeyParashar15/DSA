package Trees;

public class BalanncedTreeOrNot {

    /**
     * Approach: Post-order DFS with Height Tracking
     * 
     * Algorithm:
     * 1. Use post-order traversal (left, right, node) to process subtrees before parent
     * 2. For each node, recursively calculate height of left and right subtrees
     * 3. If subtree is already unbalanced (height = -1), propagate -1 up the tree
     * 4. Check if current node satisfies balance condition: |leftHeight - rightHeight| <= 1
     * 5. Return -1 if unbalanced, otherwise return max(leftHeight, rightHeight) + 1
     * 
     * Time Complexity: O(n) - visit each node once
     * Space Complexity: O(h) - recursion stack depth (h = height)
     * 
     * @param node root node of the tree
     * @return height of tree if balanced, -1 if unbalanced
     */
    public int balancedOrNot(Node node){
        if(node == null){
            return 0;
        }
        int lh = balancedOrNot(node.left);
        if(lh == -1) return -1;
        int rh = balancedOrNot(node.right);
        if(rh == -1) return -1;
        if((Math.abs(lh-rh)) >1) return -1;
        return Math.max(lh, rh) +1;
    }
}
