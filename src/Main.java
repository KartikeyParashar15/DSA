import Trees.*;

import java.util.List;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        Node node = new Node(1);
        node.left = new Node(2);
        node.right = new Node(5);
        node.left.left = new Node(4);
        node.left.right = new Node((3));
        node.right.left = new Node(10);
        node.right.right = new Node(11);
        node.right.right.left = new Node(12);
        node.right.right.left.left = new Node(12);


        ZigZagTraversal in = new ZigZagTraversal();
       List<List<Integer>> res =  in.zigZag(node);
       for(List<Integer> ans1 : res){
           for(int i : ans1){
               System.out.print(i + " ");
           }
        }

    }


}