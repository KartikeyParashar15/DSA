package Trees;

import java.util.ArrayList;
import java.util.List;

/**
 * Boundary Level Traversal (or Boundary Traversal):
 * Traverse the tree boundary in clockwise order.
 * Components: Left boundary (non-leaf) → Leaves → Right boundary (non-leaf, reverse)
 * 
 * Approach: Three-Phase Boundary Collection
 * 
 * Algorithm:
 * Phase 1: Add left boundary (excluding leaves, top to bottom)
 *   - Start from root.left, keep going left
 *   - If no left child exists, go right
 *   - Add non-leaf nodes only
 * 
 * Phase 2: Add all leaf nodes (in-order traversal)
 *   - Use DFS to find all leaves
 *   - Leaves are nodes with no children
 * 
 * Phase 3: Add right boundary (excluding leaves, bottom to top)
 *   - Start from root.right, keep going right
 *   - If no right child exists, go left
 *   - Add non-leaf nodes only
 *   - Reverse the order (add from end to start) for clockwise flow
 * 
 * Why three separate phases?
 * - Left boundary goes downward (root to leaf)
 * - Right boundary goes upward (leaf to root)
 * - Leaves fill the middle
 * - Separating them prevents duplicates
 * 
 * Time Complexity: O(n) - visit each node once
 * Space Complexity: O(h) - recursion stack for leaf traversal
 * 
 * Example Tree:
 *        1
 *       / \
 *      2   3
 *     / \   \
 *    4   5   6
 * 
 * Boundary Traversal: [1, 2, 4, 5, 6, 3]
 * - Left: 1, 2 (3 not added as root)
 * - Leaves: 4, 5, 6
 * - Right: 3
 */
public class BoundaryLevelTraversal {

    /**
     * Check if a node is a leaf (no children)
     */
    public boolean isLeaf(Node node){
        return node.left == null && node.right == null;
    }
    /**
     * Add left boundary nodes (excluding leaves) in TOP-TO-BOTTOM order
     * Traverse: Always prefer left, if unavailable go right
     * Skip leaves (they're added separately)
     */
    public void addLeftBoundary(Node node, ArrayList<Integer> res){
        Node curr = node.left;
        while(curr != null){
            if(isLeaf(curr)== false) res.add(curr.data);
            if(curr.left != null) curr = curr.left;
            else curr = curr.right;
        }
    }

    /**
     * Add right boundary nodes (excluding leaves) in BOTTOM-TO-TOP order
     * Traverse: Always prefer right, if unavailable go left
     * Skip leaves (they're added separately)
     * Note: temp list is collected but not used (appears to be incomplete implementation)
     */
    public void addRightBoundary(Node node, ArrayList<Integer> res){
        Node curr = node.right;
        ArrayList<Integer> temp = new ArrayList<>();

        while(curr != null){
            if(isLeaf(curr)== false) temp.add(curr.data);
            if(curr.right != null) curr = curr.right;
            else curr = curr.left;
        }
        int i;
        for(i= temp.size()-1; i>=0; --i){
            res.add(temp.get(i));
        }
    }
    /**
     * Add all leaf nodes using DFS (in-order)
     * A leaf is a node with both left and right children as null
     */
    public void addLeaves(Node node, ArrayList<Integer> res){
        if(isLeaf(node)){
            res.add(node.data);
            return;
        }
        if(node.left != null) addLeaves(node.left, res);
        if(node.right != null) addLeaves(node.right, res);
    }
}
