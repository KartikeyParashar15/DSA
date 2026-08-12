package Trees;

import java.util.ArrayList;
import java.util.List;

/**
 * Morris In-Order Traversal:
 * Traverse a binary tree in in-order without using extra space (no stack or recursion).
 * In-Order: Left → Node → Right
 * 
 * Core Concept:
 * - Use the tree structure itself to navigate (threading)
 * - Create temporary links (threads) to successor nodes
 * - These threads help us "remember" where to go next
 * - After using a thread, destroy it to restore tree structure
 * 
 * Key Insight:
 * - Every node has a right pointer
 * - In-order traversal visits left subtree, then node, then right subtree
 * - We can use a node's unused right pointer to point back to its in-order successor
 * - This creates "threads" that help us navigate without a stack
 * 
 * Visual Concept:
 * NORMAL TREE:        THREADED TREE (Morris):
 *     1                    1
 *    / \                  / \
 *   2   3    ──────→     2   3 ←────┐
 *  / \                  / \ \       │
 * 4   5                4   5 ┴──────┘ (thread to successor)
 * 
 * Approach: In-Order Traversal with Thread Creation & Destruction
 * 
 * Algorithm:
 * Step 1: Start with current = root
 * 
 * Step 2: Process current node
 *         if(current.left == null)
 *         {
 *             // No left subtree: print current, move right
 *             res.add(current.data)
 *             current = current.right
 *         }
 *         else
 *         {
 *             // Left subtree exists: we need to thread it
 *         }
 * 
 * Step 3: When left subtree exists
 *         Find the RIGHTMOST node in left subtree (in-order predecessor)
 *         ├─ This node's right pointer is unused (points to null or already threaded)
 *         └─ We'll use it to thread back to current node
 * 
 * Step 4: Check if threading already exists
 *         if(leftChild.right == curr)
 *         {
 *             // Thread already exists! This is second visit
 *             // Left subtree is completely processed
 *             res.add(current.data)  // Print current (in-order timing)
 *             leftChild.right = null  // Destroy thread (restore tree)
 *             current = current.right
 *         }
 *         else
 *         {
 *             // First visit: create thread
 *             leftChild.right = curr  // Thread back to current
 *             current = current.left  // Move to left subtree
 *         }
 * 
 * Why In-Order Traversal Works?
 * ┌──────────────────────────────────────────────────────┐
 * │ FIRST VISIT to node (via left child):               │
 * │ - Left subtree not processed yet                     │
 * │ - Create thread to remember we need to visit node   │
 * │ - Go left                                            │
 * │                                                      │
 * │ SECOND VISIT to node (via thread):                  │
 * │ - Left subtree IS processed                         │
 * │ - THIS IS IN-ORDER TIME to print node              │
 * │ - Destroy thread, move right                        │
 * └──────────────────────────────────────────────────────┘
 * 
 * Time Complexity: O(n) - visit each node at most 2 times
 * Space Complexity: O(1) - only pointers, no extra space!
 * 
 * Example Trace:
 * Tree:
 *        1
 *       / \
 *      2   3
 *     / \
 *    4   5
 * 
 * In-Order should be: 4, 2, 5, 1, 3
 * 
 * STEP-BY-STEP:
 * ─────────────
 * 
 * curr=1, left exists (2)
 * ├─ Find rightmost in left subtree: 5
 * ├─ Check: 5.right == 1? NO (first visit)
 * ├─ Thread: 5.right = 1
 * ├─ Move left: curr = 2
 * Tree now: 5 has thread to 1
 * 
 * curr=2, left exists (4)
 * ├─ Find rightmost in left subtree: 4
 * ├─ Check: 4.right == 2? NO (first visit)
 * ├─ Thread: 4.right = 2
 * ├─ Move left: curr = 4
 * Tree now: 4 has thread to 2
 * 
 * curr=4, left=null ✓
 * ├─ Print 4 → res=[4]
 * ├─ Move right (thread): curr = 2
 * 
 * curr=2, left exists (4)
 * ├─ Find rightmost in left subtree: 4
 * ├─ Check: 4.right == 2? YES (second visit!)
 * ├─ This means left subtree of 2 is done
 * ├─ Print 2 (in-order timing) → res=[4, 2]
 * ├─ Destroy thread: 4.right = null
 * ├─ Move right: curr = 5
 * 
 * curr=5, left=null ✓
 * ├─ Print 5 → res=[4, 2, 5]
 * ├─ Move right (thread): curr = 1
 * 
 * curr=1, left exists (2)
 * ├─ Find rightmost: 5
 * ├─ Check: 5.right == 1? YES (second visit!)
 * ├─ Print 1 → res=[4, 2, 5, 1]
 * ├─ Destroy thread: 5.right = null
 * ├─ Move right: curr = 3
 * 
 * curr=3, left=null ✓
 * ├─ Print 3 → res=[4, 2, 5, 1, 3]
 * ├─ Move right: curr = null
 * 
 * Loop ends (curr = null)
 * 
 * RESULT: [4, 2, 5, 1, 3] ✓ In-order!
 * 
 * Key Advantages:
 * - NO extra space (no stack/recursion)
 * - O(1) space complexity vs O(h) for normal traversal
 * - Still visits each node exactly twice
 * - Restores tree structure after traversal
 * 
 * NOTE: Code has bug on line 11 (condition should check curr != null)
 */
public class MorrisTraversal {

    /**
     * Perform in-order traversal using Morris threading
     * Space-efficient: O(1) extra space, no recursion stack
     * 
     * @param node root node of tree
     * @return ArrayList with in-order traversal: Left, Node, Right
     */
    public List<Integer> morris(Node node){
        ArrayList<Integer> res = new ArrayList<>();
        Node curr = node;
        
        // Process nodes: continue while we have nodes to process
        while(curr != null){
            // CASE 1: No left subtree (leaf or right-only subtree)
            if(curr.left == null){
                // This is in-order timing: print current node
                res.add(curr.data);
                // Move to right child
                curr = curr.right;
            }
            // CASE 2: Left subtree exists
            else {
                // STEP 1: Find the RIGHTMOST node in left subtree
                // This is the in-order predecessor (last node before current in in-order)
                Node leftChild = curr.left;

                // STEP 2: Traverse right until we reach rightmost node
                while (leftChild.right != null) {
                    leftChild = leftChild.right;
                }
                leftChild.right = curr;
                Node temp = curr;
                curr = curr.left;
                temp.left=  null;

            }
        }
        return res;
    }
}
