package Trees;

import java.util.List;

/**
 * Print Path from Root to a Target Node:
 * Find and print the path from root to a specific target node in a binary tree.
 * The path includes all nodes from root down to the target node.
 * 
 * Core Concept:
 * - Build path incrementally as we traverse the tree
 * - When target is found, path is already constructed
 * - If target not found in a subtree, backtrack by removing nodes from path
 * - Only keep path if it leads to target
 * 
 * Visual Example:
 *        1
 *       / \
 *      2   3
 *     / \
 *    4   5
 * 
 * Find path to node 5:
 * Path: [1, 2, 5]
 * 
 * Approach: DFS with Backtracking
 * 
 * Algorithm:
 * Step 1: Base case - null node
 *         if(node == null) return false
 *         Cannot find target in null subtree
 * 
 * Step 2: Add current node to path
 *         ans.add(node.data)
 *         Optimistic assumption: this node is on the path to target
 * 
 * Step 3: Check if current node is target
 *         if(node.data == a) return true
 *         Found it! Keep current path and return true
 * 
 * Step 4: Recursively search in left and right subtrees
 *         if(rootToNode(node.left, ans, a) || rootToNode(node.right, ans, a))
 *         {
 *             return true;
 *         }
 *         If target found in EITHER subtree, return true
 *         Path remains intact (containing target)
 * 
 * Step 5: Backtrack if target not found
 *         ans.remove(ans.size()-1)
 *         Remove current node from path (we were wrong about it being on path)
 *         return false
 * 
 * Key Concept: Backtracking
 * - Add node optimistically
 * - If target found → keep node in path, return true
 * - If target not found in subtrees → remove node (backtrack)
 * 
 * Why Backtracking Works:
 * ┌─────────────────────────────────────────────────────┐
 * │ Search path (1→2→4):     4 is not target           │
 * │ Backtrack:               Remove 4 from path        │
 * │ Continue search (1→2→5): 5 is target → SUCCESS!    │
 * │ Return path:             [1, 2, 5]                 │
 * └─────────────────────────────────────────────────────┘
 * 
 * Time Complexity: O(n) - visit each node once in worst case
 * Space Complexity: O(h) - recursion stack (h = height)
 *                   + O(h) - path list at most h elements
 * 
 * Example Trace:
 *        1
 *       / \
 *      2   3
 *     / \
 *    4   5
 * 
 * Finding path to 5:
 * 
 * Step 1: Visit 1, Add [1], Check: 1==5? NO
 *   Step 2: Visit 2, Add [1,2], Check: 2==5? NO
 *     Step 3: Visit 4, Add [1,2,4], Check: 4==5? NO
 *       Step 4: Visit null → return false
 *       Step 5: Visit null → return false
 *       Step 6: Backtrack! Remove 4 → [1,2]
 *     Step 3: Visit 5, Add [1,2,5], Check: 5==5? YES → return true
 *   Step 2: Found! Return true (keep path [1,2,5])
 * 
 * RESULT: Path found = [1, 2, 5] ✓
 */
public class PrintRootToNodePath {

    /**
     * Find and build path from root to target node using DFS with backtracking
     * 
     * @param node current node being visited
     * @param ans list to store the path from root to target
     * @param a target node value to find
     * @return true if path to target is found (path is in 'ans'), false otherwise
     */
    public boolean rootToNode(Node node, List<Integer> ans, int a){
        // Base case: Null node reached
        // Cannot find target in non-existent subtree
        if(node == null){
            return false;
        }
        
        // Step 1: Add current node to path
        // Optimistic: assume this node is on the path to target
        ans.add(node.data);
        
        // Step 2: Check if current node is the target
        // If found, return true immediately (path is complete)
        if(node.data == a){
            return true;
        }
        
        // Step 3: Search left and right subtrees
        // Use OR (||) - target found in EITHER subtree means success
        if(rootToNode(node.left, ans, a) || rootToNode(node.right, ans, a)){
            return true;  // Found! Path remains intact in 'ans'
        }
        
        // Step 4: Backtrack - target not found in this subtree
        // Remove current node from path since it doesn't lead to target
        ans.remove(ans.size()-1);
        return false;
    }
}
