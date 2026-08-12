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

        Node root = new Node(15);
        root.left = new Node(8);
        root.right = new Node(20);
        root.left.left = new Node(4);
        root.left.right = new Node((11));
        root.right.left = new Node(18);
        root.right.right = new Node(22);


        BinarySearchTree in = new BinarySearchTree();
        int ans=  in.bst(root, 50);
        System.out.println(ans);

    }


}