public class p8 {
    public static void main(String[] args) {
        int N = 5;
        pattern8(N);
    }

    public static void pattern8(int n){
        for(int i = n; i > 0; i--){
            for(int j = 1; j < n - i + 1; j++){
                System.out.print(" ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
