import java.util.*;

public class UnitArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int negative = 0;
            int positive = 0;
            while(n-- > 0){
                int val = sc.nextInt();
                if(val == -1) {
                    negative++;
                }else{
                    positive++;
                }
            }

            int count = 0;
            while(negative > positive || negative % 2 != 0){
                count++;
                negative--;
                positive++;
            }
            System.out.println(count);
        }
    }
}