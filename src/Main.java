import Trees.Node;

public class Main {
    public static void main(String[] args) {

        Node node = new Node(10);
        node.left = new Node(11);
        node.right = new Node(12);
        node.left.left = new Node(13);

        System.out.println("Tree structure:");
    }


}