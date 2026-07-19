import java.util.Scanner;

public class July19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            
            long currentValue = 6;
            long difference = 22;
            
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.printf("%05d", currentValue);
                    
                    if (j < i) {
                        System.out.print(" ");
                    }
                    
                    currentValue += difference;
                    difference += 16;
                }
                
                if (i < n) {
                    System.out.println();
                }
            }
        }
        
        scanner.close();
    }
}