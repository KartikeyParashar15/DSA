import Trees.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Node node = new Node(1);
        node.left = new Node(2);
        node.right = new Node(5);
        node.left.left = new Node(4);
        node.left.right = new Node((3));
        node.right.left = new Node(10);
        node.right.right = new Node(11);

        PreorderTraversal in = new PreorderTraversal();
        List<Integer> list = in.preorder(node);

        for(int num : list){
            System.out.println(num + " ");
        }

    }


}