import java.util.*;

public class GrasshopperOnALine{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while(t-- > 0){
            int x = sc.nextInt();
            int k = sc.nextInt();

            if(x % k != 0){
                sb.append(1).append("\n");
                sb.append(x).append("\n");
            }else{
                sb.append(2).append("\n");
                sb.append(1).append(" ").append(x - 1).append("\n");
            }
        }
        System.out.print(sb);
    }
}