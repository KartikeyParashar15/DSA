package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreorderIterativeTraversal {

    // Preorder (root->left->right) using iterative approach with single stack
    // Process node immediately when popped, then push children for later processing
    public List<Integer> preorder(Node node){
        List<Integer> res = new ArrayList<>();
        if (node == null) return res;
         
        Stack<Node> st = new Stack<>();
        st.push(node);
         
        // Continue while stack has nodes
        while(!st.isEmpty()){
            // Pop node and process immediately (preorder: root first)
            node = st.pop();
            res.add(node.data);
             
            // Push right first so left is processed before it (stack is LIFO)
            if(node.right != null){
                st.push(node.right);
            }
            // Push left after right (will be popped first)
            if(node.left != null){
                st.push(node.left);
            }
        }
        return res;
    }
}
