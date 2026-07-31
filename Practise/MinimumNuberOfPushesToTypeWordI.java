class Solution {
    public int minimumPushes(String word) {
        int n = word.length();
        int answer = 0;
        if(n <= 8){
            return n;
        }

        else if(n > 8 && n <= 16){
            int value = n - 8;
            answer = 2 * value;
            return answer + 8;
        }

        else if(n > 16 && n < 25){
            int value =  n - 8 - 8;
            answer = 3 * value;
            return answer + 8 + 16;
        }

        else{
            int value =  n - 8 - 8 -8;
            answer = 4 * value;
            return answer + 8 + 16 + 24;

        }


    }
}