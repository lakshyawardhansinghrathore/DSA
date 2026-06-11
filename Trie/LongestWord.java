import java.util.*;
public class LongestWord {
    static class Node{
        Node[] children = new Node[26];
        boolean eow;

        public Node(){
            for(int i= 0; i < 26; i++){
                children[i] = null;
            }
        }
    }
    public static String ans = "";

    public static void longestWord(Node root, StringBuilder curr){
        for(int i= 0; i < 26; i++){
            if(root.children[i] != null && root.children[i].eow == true){
                curr.append((char)(i + 'a'));
                if(curr.length() > ans.length()){
                    ans = curr.toString();
                }
                longestWord(root.children[i], curr);
                curr.deleteCharAt(curr.length()-1);
            }
        }
    }
}
