package Trees;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversal {

    // Level Order (BFS) traversal: visits tree level-by-level from root to leaves
    // Uses Queue to process nodes in FIFO order (breadth-first)
    // Returns list of lists where each inner list contains all nodes at that level
    public List<List<Integer>> levelorderTraversal(Node node){
        Queue<Node> queue = new LinkedList<>();
        List<List<Integer>> res = new LinkedList<List<Integer>>();
        if(node == null) return res;
         
        // Start with root node
        queue.offer(node);
         
        // Process level by level
        while(!queue.isEmpty()){
            // Get number of nodes at current level
            int num = queue.size();
            List<Integer> sublist = new LinkedList<>();
             
            // Process all nodes at current level
            for(int i = 0; i < num; i++){
                // Check left child before dequeuing
                if(queue.peek().left != null){
                    queue.offer(queue.peek().left);
                }
                // Check right child before dequeuing
                if(queue.peek().right != null){
                    queue.offer(queue.peek().right);
                }
                // Dequeue current node and add data to current level's list
                sublist.add(queue.poll().data);
            }
            // Add all nodes of this level to result
            res.add(sublist);
        }
        return res;
    }
}
