package Trees;

public class FloorInBST {

    public int floor(Node node, int key){
        int floor = -1;

        while(node != null){
            if(node.data == key){
                floor = node.data;
                return floor;
            }
            if(key > node.data){
               floor = node.data;
               node = node.right;
            }
            else{
                node = node.left;
            }
        }
        return floor;
    }
}
