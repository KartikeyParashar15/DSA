package Trees;

import java.awt.*;
import java.lang.reflect.Array;
import java.util.*;

/**
 * Vertical Level Traversal (or Vertical Order Traversal):
 * Group all nodes by their vertical column position and return them in order.
 * 
 * Core Concept:
 * - Assign a vertical distance (column number) to each node
 * - Root = 0, Left child = parent column - 1, Right child = parent column + 1
 * - Group all nodes with the same column number
 * - Return groups in column order (left to right)
 * 
 * Approach: BFS with Column Coordinate Tracking
 * 
 * Algorithm:
 * Step 1: Use BFS (Level-Order Traversal) with a custom Pair object
 *         Pair stores: (Node, ColumnNumber)
 * 
 * Step 2: Assign column numbers during traversal
 *         - Root gets column 0
 *         - Each left child gets parent_column - 1
 *         - Each right child gets parent_column + 1
 *         Example:
 *              1(col=0)
 *             / \
 *            2   3
 *          (col=-1)(col=1)
 *           / \
 *          4   5
 *       (col=-2)(col=0)
 * 
 * Step 3: Use TreeMap to automatically keep columns in sorted order
 *         - Key: Column number
 *         - Value: List of all nodes in that column (in order of visit)
 * 
 * Step 4: Flatten the map by collecting values from left column to right
 *         - TreeMap maintains sorted order by key
 *         - We iterate through map entries and add all node values
 * 
 * Why TreeMap?
 * - Automatically sorts keys in ascending order
 * - Ensures columns are processed left to right
 * - No need for manual sorting
 * 
 * Time Complexity: O(n) - visit each node once in BFS
 * Space Complexity: O(w) where w = width of tree (max nodes in a column)
 * 
 * Example Tree:
 *        1
 *       / \
 *      2   3
 *     / \   \
 *    4   5   6
 * 
 * Column Assignment:
 * - Column -2: [4]
 * - Column -1: [2]
 * - Column 0: [1, 5]
 * - Column 1: [3, 6]
 * 
 * Output: [4, 2, 1, 5, 3, 6]
 *         ↑ First (leftmost column)
 */
public class VerticalLevelTraversal {

    /**
     * Get vertical order traversal of the tree
     *
     * @param node root node of tree
     * @return ArrayList with all nodes ordered by vertical columns (left to right)
     */
    public ArrayList<Integer> verticalOrderTraversal(Node node) {
        Queue<Pair> q = new LinkedList<>();
        Map<Integer, ArrayList<Integer>> map = new TreeMap<>();  // TreeMap for automatic sorting by column

        // Step 1: Initialize BFS with root at column 0
        q.offer(new Pair(node, 0));

        // Step 2: Level-order traversal with column tracking
        while (!q.isEmpty()) {
            Pair curr = q.poll();

            // Step 3: Add node value to its column group in the map
            if (map.containsKey(curr.num)) {
                map.get(curr.num).add(curr.node.data);
            } else {
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(curr.node.data);
                map.put(curr.num, temp);
            }

            // Step 4: Enqueue left child with column = current_column - 1
            if (curr.node.left != null) {
                q.add(new Pair(curr.node.left, curr.num - 1));
            }

            // Step 5: Enqueue right child with column = current_column + 1
            if (curr.node.right != null) {
                q.add(new Pair(curr.node.right, curr.num + 1));
            }
        }

        // Step 6: Flatten the TreeMap into a single ArrayList
        // TreeMap automatically iterates from smallest column to largest
        ArrayList<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, ArrayList<Integer>> entry : map.entrySet()) {
            ans.addAll(entry.getValue());  // Add all nodes from this column
        }
        return ans;
    }
}// Return nodes in left-to-right column order

