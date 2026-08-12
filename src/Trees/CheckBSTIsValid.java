package Trees;

public class CheckBSTIsValid {

    public boolean isValidBST(Node node){
        return isValidBST(node, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValidBST(Node node, long min, long max ){
        if(node == null) return true;
        if(node.data >= max || node.data <= min) return false;
        return isValidBST(node.left, min, node.data)
                && isValidBST(node.right, node.data, max);
    }
}
