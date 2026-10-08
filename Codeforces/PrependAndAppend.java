import java.util.*;

public class PrependAndAppend{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- >  0){
            int n = sc.nextInt();
            String s = sc.next();
            int left = 0;
            int right = s.length() - 1;
            boolean found = false;
            while(left <= right){
                char l = s.charAt(left);
                char r = s.charAt(right);
                if(l != r){
                    left++;
                    right--;
                }else{
                    found = true;
                    System.out.println(right - left + 1);
                    break;
                }
            }
            if(!found){
                System.out.println(0);
            }
        }
    }
}