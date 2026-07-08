public class p9 {
    public static void main(String[] args) {
        int N = 5;
        upperpattern(N);
        downpatter(N);
    }

    public static void upperpattern(int n){
        for(int i= 1; i <= n; i++){
            for(int j = 1; j <= n - i; j++){
                System.out.print(" ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    public static void downpatter(int n){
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
