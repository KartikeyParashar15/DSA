package Trees;

public class CeilOfBST {

    public int ceil(Node node, int key){
        int ceil = -1;
        while(node != null){
            if(node.data == key){
                ceil = node.data;
                return ceil;
            }
            if(key>node.data){
                node = node.right;
            }
            else{
                ceil = node.data;
                node = node.left;
            }
        }
        return ceil;
    }
}
