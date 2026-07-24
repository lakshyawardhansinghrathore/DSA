/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        left = right = null;
    }
} */

class Solution {
    int findCeil(Node root, int x) {

        int result = -1;
        
        while(root != null){
            if (root.data == x) {
                return root.data;
            }
            
            if(root.data > x){
                result = root.data;
                root = root.left;
            }else{
                root = root.right;
            }
        }
        
        return result;
    }
}