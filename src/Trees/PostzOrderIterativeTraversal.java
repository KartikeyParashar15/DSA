package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PostzOrderIterativeTraversal {

    // Two Stack Approach: Push all nodes to s2 in reverse postorder (root->right->left),
    // then pop from s2 to get postorder (left->right->root)
    public List<Integer> postOrder(Node node){
        List<Integer> list = new ArrayList<>();
        Stack<Node> s1 = new Stack<>();
        Stack<Node> s2 = new Stack<>();
        s1.push(node);
         
        // Process all nodes: pop from s1, push to s2, then push left and right children to s1
        // This creates reverse postorder in s2
        while(!s1.isEmpty()){
            Node root =  s1.pop();
            s2.push(root);
            // Push left first so it's processed after right (since stack is LIFO)
            if(root.left != null){
                s1.push(root.left);
            }
            if(root.right != null){
                s1.push(root.right);
            }
        }
         
        // Pop from s2 to get correct postorder (left->right->root)
        while(!s2.isEmpty()){
           list.add(s2.pop().data);
        }
        return list;
    }

    // Single Stack Approach: Traverse left subtree completely, then check if right exists.
    // If no right child, add current node. If right exists, traverse right subtree first.
    // Uses backtracking when left subtree is complete.
    public List<Integer> postOrderUsingSingleStack(Node root){
        List<Integer> res = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        Node curr = root;
         
        // Continue while curr exists or stack has nodes (backtracking)
        while(curr != null || !st.isEmpty()){
            if(curr != null){
                // Go to leftmost node first
                st.push(curr);
                curr = curr.left;
            }
            else{
                // Left subtree is done, check right subtree
                Node temp = st.peek().right;
                if(temp == null){
                    // No right child, process current node and backtrack
                    temp =  st.pop();
                    res.add(temp.data);
                    // Keep popping if we're at the right of parent
                    while(!st.isEmpty() && temp == st.peek().right){
                        temp = st.pop();
                        res.add(temp.data);
                    }
                }
                else{
                    // Right child exists, move to right subtree
                    curr = temp;
                }
            }
        }
        return res;
    }
}
