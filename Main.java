import java.util.List;

import Traversal.LevelOrderTraversal;
import common.Node;
import features.*;

public class Main {
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5);
        a.left=c;
        a.right=d;
        Node e = new Node(6);
        Node f = new Node(7);
        b.left=e;
        b.right=f;
        
        List<Integer> bfs = LevelOrderTraversal.levelordertraversal(root);
        System.out.println(bfs);
    }
}
