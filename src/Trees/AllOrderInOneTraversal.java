package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class AllOrderInOneTraversal {

    /*
     * APPROACH: Single Stack Traversal with Counter State Machine
     * 
     * KEY IDEA:
     * Instead of three separate traversals, use ONE stack and visit each node 3 times
     * at different "states" (counters). Each state corresponds to a traversal:
     * - State 1 (Counter=1): First visit → add to PREORDER
     * - State 2 (Counter=2): Second visit → add to INORDER
     * - State 3 (Counter=3): Third visit → add to POSTORDER
     * 
     * HOW IT WORKS:
     * 1. Start with root pushed as Pair(root, 1)
     * 2. Pop Pair(node, counter):
     *    - If counter==1: Add to preorder, increment counter to 2, push back Pair(node,2)
     *      Then push left child as Pair(left, 1) for immediate processing
     *    - If counter==2: Add to inorder, increment counter to 3, push back Pair(node,3)
     *      Then push right child as Pair(right, 1) for immediate processing
     *    - If counter==3: Add to postorder (final visit, don't push back)
     * 
     * WHY THIS WORKS:
     * Stack LIFO order ensures:
     * - When we push back Pair(node,2), then push Pair(left,1):
     *   Pair(left,1) will pop first → processes entire left subtree
     *   Then Pair(node,2) pops → we're at inorder position (after left)
     * - When we push back Pair(node,3), then push Pair(right,1):
     *   Pair(right,1) will pop first → processes entire right subtree
     *   Then Pair(node,3) pops → we're at postorder position (after both children)
     * 
     * TIME: O(n) - each node visited exactly 3 times
     * SPACE: O(h) - stack depth equals tree height
     * 
     * ADVANTAGE: Single pass through tree captures all three orderings simultaneously
     */
    
    // All traversals in single pass using a Pair (node, counter)
    // Counter tracks state: 1=preorder, 2=inorder, 3=postorder
    // Each node is visited 3 times at different counter values
    public void allOrderTraversal(Node node){
        Stack<Pair> st = new Stack<>();
        st.push(new Pair(node, 1));
        List<Integer> preorder = new ArrayList<>();
        List<Integer> inOrder = new ArrayList<>();
        List<Integer> postOrder = new ArrayList<>();

        // Process while stack has nodes
        while(!st.isEmpty()){
            Pair pair = st.pop();

            // Counter == 1: First visit (Preorder - process root first)
            if(pair.num == 1){
                preorder.add(pair.node.data); // Add to preorder immediately
                pair.num++; // Increment counter for next visit
                st.push(pair); // Push back for next iteration
                // Push left child with counter=1 (will be processed immediately)
                if(pair.node.left != null){
                    st.push(new Pair(pair.node.left, 1));
                }
            }

            // Counter == 2: Second visit (Inorder - after left subtree)
            else if(pair.num == 2){
                inOrder.add(pair.node.data); // Add to inorder (after left, before right)
                pair.num++; // Increment counter
                st.push(pair); // Push back for third visit
                // Push right child with counter=1 (will be processed immediately)
                if(pair.node.right != null){
                    st.push(new Pair(pair.node.right, 1));
                }
            }
             
            // Counter == 3: Third visit (Postorder - after both subtrees)
            else{
                postOrder.add(pair.node.data); // Add to postorder (after both children)
            }
        }

        // Print all three traversals
        for(int num : preorder){
            System.out.print(num + " ");
        }
        System.out.println();
        for(int num : inOrder){
            System.out.print(num + " ");
        }
        System.out.println();
        for(int num : postOrder){
            System.out.print(num + " ");
        }
    }
}
