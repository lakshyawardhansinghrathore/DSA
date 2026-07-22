import java.util.*;

public class BinarryTreeMaxPathSum{
    static class Node{
        int val;
        Node left;
        Node right;

        Node(int data){
            this.val = val;
        }
    }

    int maxValue = Integer.MIN_VALUE;
    public int maxPathSum(Node root) {
        maxDown(root);
        return maxValue;
    }

    public int maxDown(Node root){
        if(root == null){
            return 0;
        }

        int leftGain = Math.max(maxDown(root.left), 0);
        int rightGain = Math.max(maxDown(root.right), 0);

        int PassThroughNode = leftGain + rightGain + root.val;
        maxValue = Math.max(maxValue, PassThroughNode);
        return Math.max(leftGain, rightGain) + root.val;
    }
}