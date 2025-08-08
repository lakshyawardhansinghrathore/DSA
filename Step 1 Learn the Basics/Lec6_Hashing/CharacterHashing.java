// Given String = "abcdabefc" and Queries = [a,c,z] Need to calculate the occurances of a,c,z

//Brute Force Approach (Same as Number Hashing TC = O(Q*N) 
class CharacterHashing {
	public static void main(String[] args) {
		String str = "aabbsaab";
		char target = 'a';
		System.out.println(f(target, str));
	}
	static int f (char c, String s){
		int count = 0; 
		for(int i = 0; i< s.length(); i++) {
			if(s.charAt(i) == c) {
				count++;
			}
		}
		return count;
	}
}

//Optimized Approach Using Hashing
// -> We use ASCII values

// Case 1 -> if String contains only lowercase Letters 'a' -> 0, 'b' -> 2 ... 'z' -> 25. Formula =  hash[s[i] -'a'] += 1
import java.util.*;
public class CharacterHashing {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String s;
		s = sc.next();

		//precompute:
		int[] hash = new int[26];
		for(int i = 0; i < s.length(); i++) {
			hash[s.charAt(i) - 'a']++;
		}

		int q;
		q = sc.nextInt();
		while (q-- > 0) {
			char c;
			c = sc.next().charAt(0);
			//fetch:
			System.out.println(hash[c - 'a']);
		}
	}
}

//Case 2 If the String contains only uppercase letter -> ‘A’ -> 0, ‘B’ -> 1, ‘C’ -> 2,....., ‘Z’ -> 25. Formula = corresponding value = given character - 'A'

// Case 3 ->  If the string contains both uppercase and lowercase letters: Since 256 characters are total available so hash array of size 256 is made => This metthod applies to both Case 2 and Case 1
import java.util.*;
public class CharacterHashing {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String s;
		s = sc.next();

		//precompute:
        int[] hash = new int[256];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i)]++;
        }

        int q;
        q = sc.nextInt();
        while (q-- > 0) {
            char c;
            c = sc.next().charAt(0);
            // fetch:
            System.out.println(hash[c]);
        }
    }
}
