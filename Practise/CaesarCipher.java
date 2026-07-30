import java.util.*;
public class CaesarCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int k = sc.nextInt();
        StringBuilder ans = new StringBuilder();

        if(k <= 0){
            System.out.println("INVALID INPUT");
            return;
        }

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                char temp = (char) ('0' + (ch  - '0' + k) % 10);
                ans.append(temp);
            }

            else if(Character.isUpperCase(ch)){
                char temp = (char) ('A' + (ch - 'A' + k)% 26);
                ans.append(temp);
            }

            else if(Character.isLowerCase(ch)){
                char temp = (char)('a' + (ch - 'a' + k) % 26);
                ans.append(temp);
            }

            else if(ch == ' '){
                ans.append(' ');
            }
            else{
                ans.append(ch);
            }
        }
        System.out.println(ans);
    }
}
