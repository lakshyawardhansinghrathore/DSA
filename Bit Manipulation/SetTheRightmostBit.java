class Solution {
    
    public static int setRightmostUnsetBit(int n) {
        return n | (n + 1);
    }
}

public class SetTheRightmostBit {
    public static void main(String[] args) {
        int n = 10; 

        int result = Solution.setRightmostUnsetBit(n);

        System.out.println("Number after setting rightmost unset bit: " + result); // Output: 11
    }
}