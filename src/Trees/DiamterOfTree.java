package Trees;

/**
 * Diameter of Tree:
 * Find the longest path between any two nodes in a binary tree.
 * The path does NOT need to pass through the root.
 * 
 * Approach: Post-order DFS with Diameter Tracking
 * 
 * Algorithm:
 * 1. Use post-order traversal to calculate height of each subtree
 * 2. At each node, calculate potential diameter: leftHeight + rightHeight
 *    (longest path passing through this node)
 * 3. Update global maximum diameter if current path is longer
 * 4. Return height of current subtree (1 + max height of children)
 * 
 * Key Insight: Diameter at a node = sum of two longest paths from that node
 * (one from left subtree, one from right subtree)
 * 
 * Time Complexity: O(n) - visit each node once
 * Space Complexity: O(h) - recursion stack (h = height)
 */
public class DiamterOfTree {

    /**
     * Helper method to calculate diameter using DFS
     * 
     * @param node current node
     * @param diameter array to track max diameter found (passed by reference)
     * @return height of subtree rooted at node
     */
    public int diametere(Node node, int[] diameter){
        if(node == null){
            return 0;
        }
        int lh = diametere(node.left, diameter);
        int rh = diametere(node.right, diameter);
        diameter[0] = Math.max(diameter[0], (lh + rh));
        return 1+ Math.max(lh, rh);
    }

    /**
     * Public wrapper to find diameter of the tree
     * 
     * @param node root node of tree
     * @return length of diameter (number of edges/nodes in longest path)
     */
    public int diameter(Node node){
        int[] red = new int[1];
        diametere(node, red);
        return red[0];
    }
}
