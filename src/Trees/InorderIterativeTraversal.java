package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InorderIterativeTraversal {

    public List<Integer> inorder(Node root){
        List<Integer> res = new ArrayList<>();
        if(root == null){
            return res;
        }
        Node node = root;
        Stack<Node> st = new Stack<>();
        while(true){
            if(node !=null){
                st.push(node);
                node = node.left;
            }
            else{
                if(st.isEmpty()){
                    break;
                }
                node = st.pop();
                res.add(node.data);
                node =node.right;
            }
        }
        return res;
    }
}
