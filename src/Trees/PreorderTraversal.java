package Trees;

import java.util.ArrayList;
import java.util.List;

public class PreorderTraversal {

    public void recursivePreorder(Node node, List<Integer> list){
        if(node == null){
            return;
        }
        list.add(node.data);
        recursivePreorder(node.left, list);
        recursivePreorder(node.right, list);
    }

    public List<Integer> preorder(Node node){
        List<Integer> arr = new ArrayList<>();
        recursivePreorder(node, arr);
        return arr;
    }
}
