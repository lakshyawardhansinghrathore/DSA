public class ValidParenthesisString {
    public boolean checkValidString(String s) {
        int openCount = 0;
        int closedCount = 0;
        int length = s.length();

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '(' || c == '*'){
                openCount++;
            }else{
                openCount--;
            }

            if(openCount < 0){
                return false;
            }
        }

        for(int i = length - 1; i>= 0; i--){
            char c = s.charAt(i);
            if(c == ')' || c == '*'){
                closedCount++;
            }else{
                closedCount--;
            }

            if(closedCount < 0){
                return false;
            }
        }

        return true;
    }
}
