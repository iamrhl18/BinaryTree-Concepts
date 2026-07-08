package Traversal;

import common.Node;

public class PreorderTraversal {
        public static void preorder(Node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }
}
