package Trees;

public class InsertNewNode {

    public Node newNode(Node node, int val){
        if(node == null) new Node(0);
        Node curr = node;
        while(node != null){
            if(curr.data <= val){
                if(curr != null) curr = curr.right;
                else{
                    curr.right = new Node(val);
                    break;
                }
            }
            else{
                if(curr.left != null) curr = curr.left;
                else{
                    curr.left = new Node(val);
                    break;
                }
            }
        }
    }
}
