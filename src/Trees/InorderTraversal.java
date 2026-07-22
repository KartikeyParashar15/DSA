package Trees;

import java.util.ArrayList;
import java.util.List;

public class InorderTraversal {

    public void recursiveInorder(Node node, List<Integer> list){
        if(node == null){
            return;
        }

        recursiveInorder(node.left, list);
        list.add(node.data);
        recursiveInorder(node.right, list);
    }

    public List<Integer> inorder(Node node){
        List<Integer> arr =  new ArrayList<>();
        recursiveInorder(node, arr);
        return arr;
    }
}
