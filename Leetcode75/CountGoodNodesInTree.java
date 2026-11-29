import java.util.*;

class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val,TreeNode left,TreeNode right){
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution{
    public int goodNodes(TreeNode root){
        dfs(root, root.val);
    }

    public static int dfs(TreeNode root, int maxSofar){
        if(root == null){
            return 0;
        }

        int count = 0;

        if(root.val >= maxSofar){
            count = 1;
            maxSofar = root.val;
        }

        int left = dfs(root.left, maxSofar);
        int right = dfs(root.right, maxSofar);

        return count + left+ right;
    }
}