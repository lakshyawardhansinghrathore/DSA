import java.util.*;
public class SequenceGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcases = sc.nextInt();
        while(testcases-- > 0){
            int n = sc.nextInt();
            int[] b = new int[n];

            for(int i = 0; i < n; i++){
                b[i]= sc.nextInt();
            }

            ArrayList<Integer> a = new ArrayList<>();

            a.add(b[0]);

            for(int i = 1; i < n; i++){
                if(b[i - 1] > b[i]){
                    a.add(1);
                }
                a.add(b[i]);
            }

            System.out.println(a.size());

            for(int x : a){
                System.out.println(x + " ");
            }
            System.out.println();
        }
    }
}
