class RemoveOutermostPartheses {
    public String removeOuterParentheses(String s) {
        int counter = 0;
        StringBuilder ans = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == ')'){
                counter--;
            }

            if(counter != 0){
                ans.append(ch);
            }

            if(ch == '('){
                counter++;
            }
        }
        return ans.toString();
 
        /* Stack Approach ->
        Stack<Character> bracket = new Stack<>();
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                if(bracket.size()>0){
                    sb.append(s.charAt(i));
                }
                bracket.push(s.charAt(i));
            }else{
                bracket.pop();
                if(bracket.size()>0){
                    sb.append(s.charAt(i));
                }
            }
        }
        return sb.toString();
        */
    }
}