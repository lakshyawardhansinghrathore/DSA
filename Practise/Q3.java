import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            if (sc.hasNextInt()) {
            int r = sc.nextInt(); 
            int c = sc.nextInt(); 
            
            int[][] matrix = new int[r][c];

            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            int maxRowSum = 0;
            for (int i = 0; i < r; i++) {
                int currentRowSum = 0;
                for (int j = 0; j < c; j++) {
                    currentRowSum += matrix[i][j];
                }
                if (currentRowSum > maxRowSum) {
                    maxRowSum = currentRowSum;
                }
            }

            int maxColSum = 0;
            for (int j = 0; j < c; j++) {
                int currentColSum = 0;
                for (int i = 0; i < r; i++) {
                    currentColSum += matrix[i][j];
                }
                if (currentColSum > maxColSum) {
                    maxColSum = currentColSum;
                }
            }

            int luckyNumber = maxRowSum + maxColSum;
            System.out.println(luckyNumber);
        }
        
        sc.close();
    }
}