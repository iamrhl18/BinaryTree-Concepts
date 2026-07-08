package Traversal;

import common.Node;

public class InOrderTraversal {
        public static void inorder(Node root){
        if(root==null) return;
        
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }
}
