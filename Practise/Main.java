import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int R1 = sc.nextInt();
        int N = sc.nextInt();
        int R2 = sc.nextInt();
        int X = sc.nextInt();

        int hours = X / 60;
        
        int totalCost = 0;

        totalCost += (N * R1);

        if (hours > N) {
            totalCost += (hours - N) * R2;
        }

        System.out.println(totalCost);
        
        sc.close();
    }
}