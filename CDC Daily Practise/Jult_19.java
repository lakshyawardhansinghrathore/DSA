import java.util.Scanner;

public class Jult_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int amount = sc.nextInt();
            
            int[] denominations = {500, 100, 50, 20, 10, 5, 2, 1};
            
            for (int i = 0; i < denominations.length; i++) {
                int note = denominations[i];
                
                int count = amount / note;
                
                System.out.println(note + " = " + count);
                
                amount = amount % note; 
            }
        }
        sc.close();
    }
}