import java.util.*;

class LeafSimilarTree {
     int val;
     TreeNode left;
     TreeNode right;
     LeafSimilarTree() {}
     LeafSimilarTree(int val) { this.val = val; }
     LeafSimilarTree(int val, TreeNode left, TreeNode right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
}
 
class Solution {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> val1 = new ArrayList<>();
        ArrayList<Integer> val2 = new ArrayList<>();
        
        dfs(root1, val1);
        dfs(root2, val2);

        return val1.equals(val2);
    }

    public static void dfs(TreeNode root, ArrayList<Integer> value){
        if(root == null){
            return;
        }
        if(root.left == null && root.right == null){
            value.add(root.val);
            return;
        } 
        dfs(root.left, value);
        dfs(root.right, value);
    }
}