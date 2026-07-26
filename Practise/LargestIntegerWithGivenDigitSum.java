public class LargestIntegerWithGivenDigitSum {
    public static int funct(int n, int s){
        if(9 * n < s){
            return -1;
        }

        int answer = 0;

        for(int i = 0; i < n; i++){
            int digit = Math.min(9, s);
            s -= digit;
            
            answer += answer * 10 + digit;
        }

        return answer;
    }
}
