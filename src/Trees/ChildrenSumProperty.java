package Trees;

/**
 * Children Sum Property:
 * Modify a binary tree such that each node's value equals the sum of its children's values.
 * This is called "Children Sum Property" or "Children Sum to Parent".
 * 
 * Core Concept:
 * - For every node: node.data = left_child.data + right_child.data
 * - Leaf nodes can have any value
 * - The modification is done in-place on the tree
 * 
 * Visual Example:
 * BEFORE:
 *      10          PROBLEM: 10 ≠ 2 + 3 (10 > 5)
 *     /  \
 *    2    3
 *   / \
 *  1   2
 * 
 * AFTER:
 *      4           SUCCESS: 4 = 2 + 2 ✓
 *     /  \
 *    2    2
 *   / \
 *  1   2
 * 
 * Approach: Post-Order DFS with Two-Pass Processing
 * 
 * Algorithm:
 * Step 1: Base case - null node
 *         if(node == null) return
 *         Leaf nodes will have no changes (sum of null = 0)
 * 
 * Step 2: PRE-RECURSION ADJUSTMENT
 *         Calculate sum of immediate children: child = left.data + right.data
 *         
 *         CASE A: If child >= node.data
 *                 (Children can support parent's value)
 *                 node.data = child
 *                 Example: parent=5, children_sum=10 → parent becomes 10
 *         
 *         CASE B: If child < node.data
 *                 (Children can't support parent's value)
 *                 Make sure one child has parent's value
 *                 Give parent's value to left child (or right if no left)
 *                 Example: parent=10, children_sum=5 → make one child=10
 *         
 *         Why? To ensure children have enough value to pass down
 * 
 * Step 3: Recursively process left and right subtrees
 *         changeTree(node.left)
 *         changeTree(node.right)
 *         This builds the property from bottom-up
 * 
 * Step 4: POST-RECURSION ADJUSTMENT (CRITICAL!)
 *         After children are adjusted, recalculate node's value
 *         tot = left.data + right.data (after children are processed)
 *         if(node has children)
 *             node.data = tot
 *         
 *         Why? Children were modified in step 3, so parent must reflect
 *              the new sum of modified children
 * 
 * Why Two Passes Needed?
 * ┌─────────────────────────────────────────────────────┐
 * │ PASS 1 (Top-Down):                                  │
 * │ - Adjust parent before going down                  │
 * │ - Ensure children have enough value                │
 * │ - Propagate parent's value if needed               │
 * │                                                    │
 * │ PASS 2 (Bottom-Up):                                │
 * │ - After children are fully processed                │
 * │ - Set parent = sum of modified children           │
 * │ - Ensures parent reflects final child values       │
 * └─────────────────────────────────────────────────────┘
 * 
 * Post-Order Magic:
 * - We must process children FIRST to know their final values
 * - Then update parent based on children's final values
 * - Top-down adjustment ensures values flow correctly
 * 
 * Time Complexity: O(n) - visit each node twice (pre + post)
 * Space Complexity: O(h) - recursion stack (h = height)
 * 
 * Example Trace:
 * BEFORE:
 *      10
 *     /  \
 *    2    3
 *   / \
 *  1   2
 * 
 * Call: changeTree(10)
 * ──────────────────
 * 
 * PRE-RECURSION:
 * ├─ At node 10 (children: 2, 3)
 * ├─ child_sum = 2 + 3 = 5
 * ├─ 5 < 10? YES
 * ├─ Set left child (2) = 10
 * └─ Now: 10, children=[10, 3]
 * 
 * RECURSION:
 * ├─ changeTree(10)  ← left child
 * │  ├─ PRE: children: 1, 2 → sum=3
 * │  ├─ 3 < 10? YES
 * │  ├─ Set left child (1) = 10
 * │  ├─ RECURSION on children
 * │  ├─ POST: node 10 = 10 + 2 = 12
 * │
 * ├─ changeTree(3)   ← right child
 * │  ├─ PRE: no children → sum=0
 * │  ├─ 0 < 3? YES
 * │  ├─ No children to update
 * │  ├─ RECURSION (nothing)
 * │  ├─ POST: has no children → stay 3
 * │
 * ├─ POST (back at root 10):
 * │  ├─ Now children are: 12, 3
 * │  ├─ tot = 12 + 3 = 15
 * │  └─ root.data = 15
 * 
 * RESULT:
 *      15
 *     /  \
 *    12   3
 *   / \
 *  10  2
 * 
 * Verification: ✓ 15 = 12 + 3, ✓ 12 = 10 + 2
 */
public class ChildrenSumProperty {

    /**
     * Modify tree to satisfy children sum property
     * Each non-leaf node's value = sum of its children's values
     * 
     * @param node current node in recursion
     */
    public void changeTree(Node node){
        // Base case: null node, no processing needed
        if(node == null){
            return;
        }
        
        // ========== PASS 1: PRE-RECURSION ADJUSTMENT ==========
        // Calculate sum of immediate children
        int child = 0;
        if(node.left != null){
            child += node.left.data;
        }
        if(node.right != null){
            child += node.right.data;
        }
        
        // Case 1: Children's sum >= node's value
        // Children can already support this value (or more)
        // Just update node to children's sum
        if(child >= node.data){
            node.data = child;  // node = child sum
        }
        // Case 2: Children's sum < node's value
        // Children can't support this value, need to boost them
        else{
            // Give parent's value to one child
            // This ensures that child can propagate the value down
            if(node.left != null){
                node.left.data = node.data;  // Boost left child
            } else if (node.right != null) {
                node.right.data = node.data;  // Or boost right child if no left
            }
        }
        
        // ========== PASS 2: RECURSION ON CHILDREN ==========
        // Process left and right subtrees
        // This ensures all descendants satisfy the property
        changeTree(node.left);
        changeTree(node.right);
        
        // ========== PASS 3: POST-RECURSION ADJUSTMENT ==========
        // After children are fully processed, update this node's value
        // to be the sum of the MODIFIED children values
        int tot = 0;
        if(node.left != null){
            tot+= node.left.data;  // Add modified left child value
        }
        if(node.right != null){
            tot+= node.right.data;  // Add modified right child value
        }
        
        // Update parent to sum of children
        // (Only if node has children, leaves stay as is)
        if(node.left != null || node.right != null){
            node.data = tot;  // Parent = final sum of modified children
        }
    }
}
