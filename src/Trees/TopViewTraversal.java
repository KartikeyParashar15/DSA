package Trees;

import java.sql.Array;
import java.util.*;

/**
 * Top View of Binary Tree:
 * View the tree from the top and collect the first visible node at each column.
 * When looking down from above, only the topmost node in each vertical line is visible.
 * 
 * Core Concept:
 * - Group nodes by column (same as Vertical Traversal)
 * - But ONLY keep the FIRST node seen in each column (using BFS)
 * - Since BFS processes level by level, first occurrence = topmost node
 * - Root = column 0, Left child = parent_col - 1, Right child = parent_col + 1
 * 
 * Approach: BFS with Column Tracking + First Occurrence Rule
 * 
 * Algorithm:
 * Step 1: Use BFS with Pair(Node, ColumnNumber)
 *         - BFS visits nodes level by level
 *         - So first node at each column = topmost node
 * 
 * Step 2: Process queue and assign column numbers
 *         - Root gets column 0
 *         - Left child: column = parent_col - 1
 *         - Right child: column = parent_col + 1
 * 
 * Step 3: Use TreeMap<Integer, Integer> (column → node value)
 *         - Key: Column number
 *         - Value: First (topmost) node value in that column
 * 
 * Step 4: KEY OPTIMIZATION - Check if map already has value for column
 *         if(map.get(curr.num) == null)  // Only add if not seen before
 *         {
 *             map.put(curr.num, curr.node.data);
 *         }
 *         This ensures we keep the FIRST (topmost) node only
 * 
 * Step 5: Flatten TreeMap into ArrayList
 *         - TreeMap automatically sorts by column number (left to right)
 *         - Extract values in order
 * 
 * Why BFS for Top View?
 * - BFS visits nodes level by level (top to bottom)
 * - First node encountered in a column = topmost node
 * - Perfect for identifying what's visible from above
 * 
 * Difference from Vertical Traversal:
 * ┌─────────────────────────────────────────────────┐
 * │ Vertical: Keep ALL nodes in each column        │
 * │ Top View: Keep ONLY FIRST node in each column  │
 * └─────────────────────────────────────────────────┘
 * 
 * Time Complexity: O(n) - visit each node once in BFS
 * Space Complexity: O(w) where w = number of unique columns
 * 
 * Example Tree:
 *        1 (col=0)
 *       / \
 *      2   3 (col=-1, col=1)
 *     / \   \
 *    4   5   6 (col=-2, col=0, col=1)
 * 
 * BFS Order: 1 → 2, 3 → 4, 5, 6
 * 
 * Column Assignment:
 * - Column -2: 4 (first: topmost)
 * - Column -1: 2 (first: topmost)
 * - Column 0: 1 (first: topmost, 5 comes later so ignored)
 * - Column 1: 3 (first: topmost, 6 comes later so ignored)
 * 
 * Top View Output: [4, 2, 1, 3]
 *                   ↑  ↑  ↑  ↑
 *             Leftmost to Rightmost visible nodes
 */
public class TopViewTraversal {

    /**
     * Get top view of the tree (what's visible from above)
     * 
     * @param node root node of tree
     * @return ArrayList with topmost node from each vertical column (left to right)
     */
    public ArrayList<Integer> topViewTraversal(Node node){
        ArrayList<Integer> ans = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();
        Map<Integer, Integer> map = new TreeMap<>();  // TreeMap: col → first node value
        
        // Step 1: Initialize BFS with root at column 0
        q.offer(new Pair(node, 0));
        
        // Step 2: Level-order traversal to find topmost node in each column
        while(!q.isEmpty()){
            Pair curr = q.poll();
            
            // Step 3: CRITICAL - Only add if column not seen before
            // This ensures we keep the FIRST (topmost) node in each column
            if(map.get(curr.num)==null){
                map.put(curr.num, curr.node.data);
            }
            
            // Step 4: Enqueue left child with column = current_col - 1
            if(curr.node.left != null){
                q.offer(new Pair(curr.node.left, curr.num-1));
            }
            
            // Step 5: Enqueue right child with column = current_col + 1
            if(curr.node.right != null){
                q.offer(new Pair(curr.node.right, curr.num+1));
            }
        }

        // Step 6: Flatten TreeMap into ArrayList
        // TreeMap automatically maintains sorted order by column
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            ans.add(entry.getValue());
        }
        return ans;  // Return topmost nodes from left to right
    }
}
