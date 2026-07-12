import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        String A = sc.next();
        String B = sc.next();
        StringBuilder result = new StringBuilder();
        

        for(int i = 0; i < A.length(); i++){
            char ch = A.charAt(i);
            

            if(B.indexOf(ch) == -1){
                result.append(ch);
            }
        }
        

        System.out.println(result.toString());
        
        sc.close();
    }
}