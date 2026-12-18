//Java
import java.util.*;

public class ReverseCharacters{
    public static void main(String[] args) {
        for(char ch = 'z'; ch >= 'a'; ch--){
            System.out.println(ch + " ");
        }
    }
}

// Python
/*
==> M1
for i in range(122, 96, -1):
    print(ch(i), end= " ")

==> M2
for ch in "zyxwvutsrqponmlkjihgfedcba":
    print(ch, end= " ")


==> M2
for ch in reversed("abcdefghijklmnopqrst"):
    print(ch, end = " ")
*/