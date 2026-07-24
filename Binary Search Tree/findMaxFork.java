/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/
class FindMaxFork {
    public int findMaxFork(Node root, int k) {
        int result = -1; 
        
        while (root != null) {
            if (root.data == k) {
                return root.data;
            }
            
            if (root.data < k) {
                result = root.data
                root = root.right;    
            } else {
                root = root.left;     
            }
        }
        
        return result;
    }
}