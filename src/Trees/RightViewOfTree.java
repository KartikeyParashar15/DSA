package Trees;

import java.util.ArrayList;
import java.util.List;

/**
 * Right View of Binary Tree:
 * View the tree from the RIGHT side and collect the last visible node at each level.
 * When looking from the right, only the rightmost node at each level is visible.
 * 
 * Core Concept:
 * - Traverse the tree level by level
 * - Capture the FIRST node encountered at each level during RIGHT-FIRST traversal
 * - First-encountered node in right-first order = rightmost node at that level
 * 
 * Approach: DFS with Right-First Traversal + Level Tracking
 * 
 * Algorithm:
 * Step 1: Use DFS with level tracking parameter
 *         - level = current depth in tree
 *         - ans.size() = number of levels processed so far
 * 
 * Step 2: KEY INSIGHT - Process RIGHT child BEFORE LEFT child
 *         - Standard DFS would do left→right
 *         - We reverse it: right→left
 *         - This ensures we hit rightmost node first at each level
 * 
 * Step 3: Check if this is first node at current level
 *         if(level == ans.size())
 *         {
 *             ans.add(node.data);  // First node at this level = rightmost node
 *         }
 *         - level == ans.size() means we haven't seen a node at this depth
 *         - When true, this MUST be the rightmost node (due to right-first order)
 * 
 * Step 4: Continue recursion
 *         - First visit right subtree (rightView(node.right, level+1, ans))
 *         - Then visit left subtree (rightView(node.left, level+1, ans))
 *         - This maintains right-first order throughout tree
 * 
 * Why Right-First Order Works:
 * ┌──────────────────────────────────────────────┐
 * │ At Level L:                                  │
 * │ ┌─ Right Subtree nodes                      │
 * │ │  └─ Rightmost node found FIRST            │
 * │ │     (because we go right-first recursively)
 * │ └─ Left Subtree nodes (processed later)     │
 * └──────────────────────────────────────────────┘
 * 
 * Why Not BFS?
 * - BFS would work but requires extra queue/memory
 * - DFS + right-first order is more elegant & space efficient
 * - Level tracking (level == ans.size()) works perfectly
 * 
 * Time Complexity: O(n) - visit each node once
 * Space Complexity: O(h) - recursion stack (h = height)
 * 
 * Example Tree:
 *        1
 *       / \
 *      2   3
 *     / \   \
 *    4   5   6
 *   /
 *  7
 * 
 * Right View: [1, 3, 6, 7]
 * 
 * Trace (Right-First):
 * Level 0: Visit 1 → size=0, level==size → Add 1 ✓
 * Level 1: Visit 3 (right) → size=1, level==size → Add 3 ✓
 * Level 1: Visit 2 (left, comes later) → size=2, level≠size → Skip
 * Level 2: Visit 6 → size=2, level==size → Add 6 ✓
 * Level 2: Visit 5 → size=3, level≠size → Skip
 * Level 2: Visit 4 → size=3, level≠size → Skip
 * Level 3: Visit 7 → size=3, level==size → Add 7 ✓
 */
public class RightViewOfTree {

    /**
     * Get right view of the tree using DFS with right-first traversal
     * 
     * @param node current node
     * @param level current depth/level in tree
     * @param ans list to store rightmost node at each level
     */
    public void rightView(Node node, int level, List<Integer> ans){
        if(node == null){
            return;  // Base case: null node, stop recursion
        }
        
        // KEY CHECK: Is this the first node at current level?
        // If level == ans.size(), we haven't added any node at this level yet
        // Combined with right-first traversal, this is the RIGHTMOST node at this level
        if(level==ans.size()){
            ans.add(node.data);  // Add rightmost node for this level
        }
        
        // CRITICAL: Process RIGHT child FIRST (not left)
        // This ensures rightmost node is encountered first at each level
        rightView(node.right, level+1, ans);
        
        // Process LEFT child after right
        // Due to right-first order, left child can't be the first at its level
        rightView(node.left, level+1, ans);
    }
}
