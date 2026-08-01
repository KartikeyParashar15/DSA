package Trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ZigZagTraversal {

    public List<List<Integer>> zigZag(Node node) {
        Queue<Node> q = new LinkedList<>();
        List<List<Integer>> result = new ArrayList<>();

        q.offer(node);
        boolean leftToRight = true;
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> subList = new ArrayList<>();
            for(int i=0; i<size; i++){
                Node root = q.poll();
                if(leftToRight){
                    subList.addLast(root.data);
                }else{
                    subList.addFirst(root.data);
                }
                if(root.left != null){
                    q.offer(root.left);
                }
                if(root.right != null){
                    q.offer(root.right);
                }

            }
            result.add(subList);
            leftToRight = !leftToRight;
        }
        return result;
    }

}
