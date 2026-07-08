package features;

import common.Node;

public class findProduct {
        public static int product(Node root){
        if(root==null) return 1;
        return root.val * product(root.left) * product(root.right);
    }
}
