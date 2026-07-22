package Trees;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversal {

    public List<List<Integer>> levelorderTraversal(Node node){
        Queue<Node> queue = new LinkedList<>();
        List<List<Integer>> res = new LinkedList<List<Integer>>();
        if(node == null) return res;
        queue.offer(node);
        while(!queue.isEmpty()){
            int num = queue.size();
            List<Integer> sublist = new LinkedList<>();
            for(int i=0; i<num;i++){
                if(queue.peek().left !=null){
                    queue.offer(queue.peek().left);
                }
                if(queue.peek().right !=null){
                    queue.offer(queue.peek().right);
                }
                sublist.add(queue.poll().data);
            }
            res.add(sublist);
        }
        return res;


    }
}
