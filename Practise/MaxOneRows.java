import java.util.*;

public class MaxOneRows{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R = sc.nextInt();
        int C = sc.nextInt();

        int[][] matrix = new int[R][C];

        for(int i = 0; i < R; i++){
            for(int j = 0; j < C; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        int maxCount = 0;
        int rowIndex = -1;

        for(int i = 0; i < R; i++){
            int currentCount = 0;
            for(int j = 0; j < C; j++){
                if(matrix[i][j] == 1){
                    currentCount++;
                }
            }

            if(currentCount > maxCount){
                maxCount = currentCount;
                rowIndex = i + 1;
            }
        }

        System.out.println(rowIndex);
        
    }
}