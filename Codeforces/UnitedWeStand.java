import java.util.*;
public class UnitedWeStand {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t  = sc.nextInt();

        StringBuilder sb = new StringBuilder();
        while(t-- > 0){
            int n = sc.nextInt();
            int[] a = new int[n];
            int max = Integer.MIN_VALUE;

            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
                max = Math.max(max, a[i]);
            }

            List<Integer> b = new ArrayList<>();
            List<Integer> c = new ArrayList<>();

            for(int i = 0; i < n; i++){
                if(a[i] == max){
                    c.add(a[i]);
                }else{
                    b.add(a[i]);
                }
            }

            if(b.isEmpty()){
                sb.append(-1).append("\n");
            }else{
                sb.append(b.size()).append(" ").append(c.size()).append("\n");

                for(int i = 0; i < b.size();i++){
                    sb.append(b.get(i));
                    if(i != b.size() - 1) sb.append(" "); 
                }
                sb.append("\n");

                for(int i= 0; i < c.size(); i++){
                    sb.append(c.get(i));
                    if(i != c.size() - 1) sb.append(" ");
                }
                sb.append("\n");
            }
        }
        System.out.println(sb);
    }
}
