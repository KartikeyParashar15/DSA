package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreorderIterativeTraversal {

    public List<Integer> preorder(Node node){
        List<Integer> res = new ArrayList<>();
        if (node == null) return  res;
        Stack<Node> st = new Stack<>();
        st.push(node);
        while(!st.isEmpty()){
            node = st.pop();
            res.add(node.data);
            if(node.right != null){
                st.push(node.right);
            }
            if(node.left != null){
                st.push(node.left);
            }
        }
        return res;
    }
}
