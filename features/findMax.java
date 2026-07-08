package features;

import common.Node;

public class findMax {
     public static int max(Node root){
        if(root==null) return Integer.MIN_VALUE;
        if(root.left == null && root.right==null) return root.val;
        return Math.max(root.val,Math.max(max(root.left),max( root.right)));
    }

}
