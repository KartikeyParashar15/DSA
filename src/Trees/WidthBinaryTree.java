package Trees;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Maximum Width of Binary Tree:
 * Find the maximum number of nodes at any level in the binary tree.
 * Width is measured as the number of nodes between the leftmost and rightmost node
 * (including null nodes if they exist in the middle).
 * 
 * Core Concept:
 * - Assign index to each node using complete binary tree indexing
 * - Root index = 0
 * - Left child index = parent_index * 2 + 1
 * - Right child index = parent_index * 2 + 2
 * - Width at a level = (rightmost_index - leftmost_index + 1)
 * 
 * Visual Example:
 *        1(0)
 *       /    \
 *      2(1)  3(2)
 *     /  \
 *   4(3) 5(4)
 * 
 * Level 0: indices [0]        → width = 1
 * Level 1: indices [1, 2]     → width = 2 - 1 + 1 = 2
 * Level 2: indices [3, 4]     → width = 4 - 3 + 1 = 2
 * 
 * Why Index-Based Approach?
 * - If tree is skewed, indices show the actual distance
 * - Example: Skewed tree with only right children
 *     1(0)
 *       \
 *        2(2)
 *          \
 *           3(6)
 *   Level 0: width = 1
 *   Level 1: width = 1 (only index 2, no nulls in our counting)
 *   Level 2: width = 1
 * 
 * Approach: BFS Level-Order with Index Assignment & Normalization
 * 
 * Algorithm:
 * Step 1: Use BFS to traverse level by level
 *         Queue stores Pair(Node, Index)
 *         Start root with index 0
 * 
 * Step 2: For each level, remember current size (number of nodes at this level)
 *         This tells us how many nodes to process
 * 
 * Step 3: KEY OPTIMIZATION - Index Normalization
 *         int min = q.peek().num;
 *         Subtract min from all indices in current level
 *         Why? Prevent integer overflow for deep/wide trees
 *         Convert all indices relative to leftmost node (make leftmost = 0)
 * 
 * Step 4: Track first and last indices in current level
 *         if(i==0) first = curr_idx;        // First node index
 *         if(i==size-1) last = curr_idx;    // Last node index
 * 
 * Step 5: Calculate width for current level
 *         width = last - first + 1
 *         The +1 accounts for counting both endpoints
 * 
 * Step 6: Update maximum width seen so far
 *         ans = Math.max(ans, width)
 * 
 * Step 7: Add children to queue with calculated indices
 *         Left child:  curr_idx * 2 + 1
 *         Right child: curr_idx * 2 + 2
 *         These follow complete binary tree indexing
 * 
 * Why Index Normalization is Critical:
 * ┌────────────────────────────────────────────────────────┐
 * │ WITHOUT normalization:                                 │
 * │ Indices grow exponentially: 0, 1-2, 3-6, 7-14, ...   │
 * │ For deep trees, indices overflow (exceed max int)      │
 * │                                                        │
 * │ WITH normalization:                                    │
 * │ Each level starts from 0: [0-1], [0-3], [0-7], ...   │
 * │ No overflow, only 32-bit numbers needed               │
 * └────────────────────────────────────────────────────────┘
 * 
 * Time Complexity: O(n) - visit each node once in BFS
 * Space Complexity: O(w) - queue stores max nodes at widest level
 * 
 * Example Trace: Complete tree
 *        1(0)
 *       /    \
 *      2(1)  3(2)
 *     /  \   / \
 *    4    5 6   7
 *   (3)  (4)(5) (6)
 * 
 * LEVEL 0:
 * ├─ min = 0
 * ├─ Process node 1 (idx=0)
 * │  ├─ curr_idx = 0 - 0 = 0
 * │  ├─ first=0, last=0
 * │  ├─ width = 0 - 0 + 1 = 1
 * │  ├─ Add children: 2(idx=1), 3(idx=2)
 * │  └─ ans = 1
 * 
 * LEVEL 1:
 * ├─ min = 1
 * ├─ Process node 2 (idx=1)
 * │  ├─ curr_idx = 1 - 1 = 0  ← Normalized!
 * │  ├─ first=0
 * │  ├─ Add children: 4(idx=3), 5(idx=4)
 * ├─ Process node 3 (idx=2)
 * │  ├─ curr_idx = 2 - 1 = 1  ← Normalized!
 * │  ├─ last=1
 * │  ├─ width = 1 - 0 + 1 = 2
 * │  ├─ Add children: 6(idx=5), 7(idx=6)
 * │  └─ ans = 2
 * 
 * LEVEL 2:
 * ├─ min = 3
 * ├─ Process nodes 4,5,6,7 with normalized indices
 * │  ├─ 4: curr_idx = 3 - 3 = 0
 * │  ├─ 5: curr_idx = 4 - 3 = 1
 * │  ├─ 6: curr_idx = 5 - 3 = 2
 * │  ├─ 7: curr_idx = 6 - 3 = 3
 * │  ├─ width = 3 - 0 + 1 = 4
 * │  └─ ans = 4
 * 
 * RESULT: Maximum width = 4 ✓
 */
public class WidthBinaryTree {

    /**
     * Find maximum width of binary tree at any level
     * Width = rightmost_index - leftmost_index + 1
     * 
     * @param node root node of tree
     * @return maximum width among all levels
     */
    public int width(Node node){
        if(node == null) return 0;
        
        // Initialize BFS with root at index 0
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(node, 0));
        int ans = 0;
        
        // Process level by level
        while(!q.isEmpty()){
            int size = q.size();  // Number of nodes at current level
            
            // KEY: Get minimum index at this level for normalization
            // This prevents integer overflow as indices grow exponentially
            int min = q.peek().num;
            
            int first = 0;  // Track first node's index in current level
            int last = 0;   // Track last node's index in current level
            
            // Process all nodes at this level
            for(int i= 0; i<size; i++){
                // Normalize index: subtract min to keep values small
                // Example: indices [1000, 1001, 1002] → [0, 1, 2]
                int curr_idx = q.peek().num - min;
                Node root = q.peek().node;
                q.poll();
                
                // Track first node (leftmost) in current level
                if(i==0) first = curr_idx;
                
                // Track last node (rightmost) in current level
                if(i == size-1) last = curr_idx;
                
                // Add left child with index: curr_idx * 2 + 1
                // This follows complete binary tree indexing
                if(root.left != null){
                    q.offer(new Pair(root.left, curr_idx *2 +1));
                }
                
                // Add right child with index: curr_idx * 2 + 2
                // Right child index always = left_child_index + 1
                if(root.right != null){
                    q.offer(new Pair(root.right, curr_idx *2 +2));
                }
                
                // Calculate width and update maximum
                // Width = distance from first to last node + 1
                ans = Math.max(ans, last-first +1);
            }
        }
        return ans;
    }
}
