public class p7 {
    public static void main(String[] args) {
        int N = 5;
        pattern7(N);
    }
    public static void pattern7(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n - i; j++){
                System.out.print(" ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}

