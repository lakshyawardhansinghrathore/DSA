import java.util.*;
public class KIsImportant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();

        while(testCases-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();

            ArrayList<Integer> list = new  ArrayList<>();
            for(int i = 0; i < n; i++){
                list.add(sc.nextInt());
            }
            long sum = 0;

            while(list.size() >= k){
                int m = list.size();
                int iv = k - 1;
                int iw = m - k;
                int v = list.get(iv);
                int w = list.get(iw);

                if(v > w){
                    sum += v;
                    list.remove(iv);
                }else{
                    sum += w;
                    list.remove(iw);
                }
            }
            System.out.println(sum);
        }
    }
}
