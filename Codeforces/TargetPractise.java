import java.util.*;
public class TargetPractise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();

        while(testcases-- > 0){
            int sum = 0;
            for(int i = 0; i < 10; i++){
                String row = sc.next();
                for(int j = 0; j < 10; j++){
                    if(row.charAt(j) == 'X'){
                        sum += Math.min(Math.min(i, j), Math.min(9 - i, 9 -j)) + 1;
                    }
                }
            }
            System.out.println(sum);
        }
    }
}
