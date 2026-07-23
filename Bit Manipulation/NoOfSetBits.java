class Solution {
    public int countSetBits(int n) {
        int count = 0;

        while (n > 0) {
            n &= (n - 1);  
            count++; 
        }

        return count;
    }
}


public class NoOfSetBits{
    public static void main(String[] args) {
        int n = 29;  

        Solution sol = new Solution();
        int result = sol.countSetBits(n);

        System.out.println("The number of set bits is: " + result);
    }
}