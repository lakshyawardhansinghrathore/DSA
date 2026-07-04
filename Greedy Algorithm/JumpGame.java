import java.util.Scanner;

public class JumpGame {
    public boolean canJump(int nums[]){
        int maxIndex = 0;
        for(int i = 0; i < nums.length; i++){
            if(i > maxIndex){
                return false;
            }
            maxIndex = Math.max(maxIndex, i + nums[i]);
        }
        return true;
    }   
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] nums = {4,3,7,1,2};
        JumpGame obj = new JumpGame();
        boolean ans = obj.canJump(nums);
        System.out.println(ans);
    } 
}
