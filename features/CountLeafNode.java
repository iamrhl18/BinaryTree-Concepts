package features;
import common.Node;

public class CountLeafNode {
    public static int countLeafNode(Node root){
        if(root==null) return 0;
        if(root.left==null && root.right==null) return 1;
        return countLeafNode(root.left) + countLeafNode(root.right);
    }
}
