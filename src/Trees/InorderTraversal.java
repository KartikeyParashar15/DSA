package Trees;

import java.util.ArrayList;
import java.util.List;

public class InorderTraversal {

    // Recursive helper: processes inorder (left->root->right) traversal
    // Base case: if node is null, return (end of subtree)
    // Recursive case: process left subtree, add current node, process right subtree
    public void recursiveInorder(Node node, List<Integer> list){
        if(node == null){
            return; // Base case: null node means end of this path
        }

        // Process left subtree first (LRR order for inorder)
        recursiveInorder(node.left, list);
         
        // Process current node (add to result after left subtree)
        list.add(node.data);
         
        // Process right subtree (after current node)
        recursiveInorder(node.right, list);
    }

    // Public wrapper method that initiates inorder traversal
    // Creates result list and calls recursive helper starting from root
    public List<Integer> inorder(Node node){
        List<Integer> arr = new ArrayList<>();
        recursiveInorder(node, arr);
        return arr;
    }
}
