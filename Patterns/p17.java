public class p17 {
    public static void main(String[] args) {
        int n = 4;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n - i; j++){
                System.out.print(" ");
            }

            for(int k = 0; k < i; k++){
                System.out.print((char)('A' + k));
            }

            for(int j = i - 2; j >= 0; j--){
                System.out.print((char)('A' + j));
            }
            System.out.println();

        }
    }
}
