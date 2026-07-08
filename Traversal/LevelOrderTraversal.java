package Traversal;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import common.Node;

public class LevelOrderTraversal {
    public static List<Integer> levelordertraversal(Node root){
        List<Integer> list = new ArrayList<>();
        if(root==null) return list;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (q.size()>0) {
            Node temp = q.peek();
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            list.add(temp.val);
            q.remove();
        }
        return list;
    }
}
