public class p14 {
    public static void main(String[] args){
        int n = 5;

        // for(int i = 1; i <= n; i++){
        //     for(char ch = 'A'; ch < 'A' + i; ch++){
        //         System.out.print(ch);
        //     }
        //     System.out.println();
        // }


        for(int i= 1; i <= n; i++){
            for(int j = 0; j < i; j++){
                System.out.print((char)('A' + j));
            }
            System.out.println();
        }
    }    
}
