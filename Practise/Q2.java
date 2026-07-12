import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        if (sc.hasNextLong()) {
            long v = sc.nextLong();
            long w = sc.nextLong();
            

            if (v >= 20 && v <= 1000000000L && 
                w >= 50 && w <= 1000000000L && 
                w % 2 == 0 && 
                v < w) {
                
                long fw = (w - 2 * v) / 2;
                long tw = v - fw;

                if (fw >= 0 && tw >= 0) {
                    System.out.println("TW= " + tw + " FW= " + fw);
                } else {
                    System.out.println("INVALID INPUT");
                }
                
            } else {

                System.out.println("INVALID INPUT");
            }
        }
        
        sc.close();
    }
}