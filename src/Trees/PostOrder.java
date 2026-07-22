package Trees;

import java.util.ArrayList;
import java.util.List;

public class PostOrder {

    public void recursivePostOrder(Node node, List<Integer> list){
        if(node == null){
            return;
        }
        recursivePostOrder(node.right, list);
        recursivePostOrder(node.left, list);
        list.add(node.data);
    }

    public List<Integer> postOrder(Node node){
        List<Integer> arr = new ArrayList<>();
        recursivePostOrder(node, arr);
        return arr;
    }
}
