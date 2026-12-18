import java.util.*;

public class StringManu{
    public static void main(String[] args) {
        String[] arr = {"apple", "hi", "banana", "cat"};

        Arrays.sort(arr);

        Arrays.sort(arr, (a,b) -> a.length() - b.length());

        Arrays.sort(arr, (a, b) -> b.compareTo(a));

        Arrays.sort(arr, (a, b) -> b.length() - a.length());

        System.out.println(Arrays.toString(arr));
    }
}