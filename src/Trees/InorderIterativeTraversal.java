package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InorderIterativeTraversal {

    // Inorder (left->root->right) using iterative approach with single stack
    // Process by going all the way left, then backtrack and process node, then go right
    public List<Integer> inorder(Node root){
        List<Integer> res = new ArrayList<>();
        if(root == null){
            return res;
        }
        Node node = root;
        Stack<Node> st = new Stack<>();
         
        // Continue until all nodes processed and stack empty
        while(true){
            if(node != null){
                // Go to leftmost node: push current and move left
                st.push(node);
                node = node.left;
            }
            else{
                // Left path exhausted: check if any nodes to process
                if(st.isEmpty()){
                    break; // All nodes processed
                }
                // Pop node (this is next in inorder), process it, then go to right subtree
                node = st.pop();
                res.add(node.data);
                node = node.right; // Move to right subtree for next iteration
            }
        }
        return res;
    }
}
