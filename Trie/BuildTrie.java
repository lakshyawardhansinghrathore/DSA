import java.util.*;

public class BuildTrie{
    static class Node{
        Node[] children = new Node[26];
        boolean eow;

        Node(){
            for(int i= 0; i < 26; i++){
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String word){
        int level = 0;
        int idx = 0;
        int len = word.length();

        Node curr = root;
        for(;level < len; level++){
            idx = word.charAt(level) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static void buildTrie(String str){
        root = new Node();
        for(int i= 0; i < str.length(); i++){
            insert(str.substring(i));
        }
    }

    public static int countNodes(Node root){
        if(root == null){
            return 0;
        }

        int count = 0;
        for(int i = 0; i < 26; i++){
            if(root.children[i] != null){
                count += countNodes(root.children[i]);
            }
        }
        return  1 + count;
    }



}