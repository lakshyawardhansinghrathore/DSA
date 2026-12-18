import java.util.*;
public class PalindromaString {
    public static void main(String[] args) {
        String s = "madam";

        String rev = new StringBuilder(s).reverse().toString();

        if(s.equals(rev)){
            System.out.println("Palindrome");
        } else{
            System.out.println("Not Palindrome");
        }
    }
}

/*
public class Main{
    public static void main(String[] args){
        String s= "madam";
        boolean isPalindrome = true;

        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
    }
}
*/


/*
// -> Python

====>> Method 1
s = "madam"
rev = s[::-1]

if s == rev:
    print("Palindrome")
else:
    print("Not Palindrome")

===>> Method 2

s = "madam"
left = 0
right = len(s) - 1

isPalindrome = True;

while left < right:
    if s[left] != s[right]:
        isPalindrome = False
        break

    left += 1
    right -= 1

    
*/
