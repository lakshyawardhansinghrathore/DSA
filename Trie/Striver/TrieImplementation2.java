import java.util.*;

class Node{
    private Node[] links;
    private int cntEndWith;
    private int cntPrefix;

    public Node(){
        links = new Node[26];
        cntEndWith = 0;
        cntPrefix = 0;
    }

    public boolean containsKey(char ch){
        return links[ch - 'a'] != null;
    }

    public Node get(char ch){
        return links[ch - 'a'];
    }

    public void put(char ch, Node node){
        links[ch - 'a'] = node;
    }

    public void increaseEnd(){
        cntEndWith++;
    }

    public void increasePrefix(){
        cntPrefix++;
    }

    public void deleteEnd(){
        cntEndWith--;
    }

    public void reducePrefix(){
        cntPrefix--;
    }

    public int getEnd(){
        return cntEndWith;
    }

    public int getPrefix(){
        return cntPrefix;
    }
}
public class TrieImplementation2 {
    private Node root;

    public TrieImplementation2(){
        root = new Node();
    }

    public void insert(String word){
        Node node = root;
        for(int i= 0; i < word.length(); i++){
            if(!node.containsKey(word.charAt(i))){
                node.put(word.charAt(i), new Node());
            }

            node = node.get(word.charAt(i));
            node.increasePrefix();
        }
        node.increaseEnd();
    }

    public int countWordsEqualTo(String word){
        Node node = root;
        for(int i = 0; i < word.length(); i++){
            if(node.containsKey(word.charAt(i))){
                node = node.get(word.charAt(i));
            }else{
                return 0;
            }
        }

        return node.getEnd();
    }

    public int countWordsStartingWith(String word){
        Node node = root;

        for(int i= 0; i < word.length(); i++){
            if(node.containsKey(word.charAt(i))){
                node = node.get(word.charAt(i));
            }
            else{
                return 0;
            }
        }
        return node.getPrefix();
    }

    public void erase(String word){
        Node node = root;

        for(int i= 0; i < word.length(); i++){
            if(node.containsKey(word.charAt(i))){
                node = node.get(word.charAt(i));
                node.reducePrefix();
            }else{
                return;
            }
        }
        node.deleteEnd();
    }

    
    public static void main(String[] args) {
        TrieImplementation2 trie = new TrieImplementation2();
        trie.insert("apple");
        trie.insert("apple");
        System.out.println("Inserting strings 'apple' twice into Trie");
        System.out.println("Count Words Equal to 'apple': " + trie.countWordsEqualTo("apple"));
        System.out.println("Count Words Starting With 'app': " + trie.countWordsStartingWith("app"));
        System.out.println("Erasing word 'apple' from Trie");
        trie.erase("apple");
        System.out.println("Count Words Equal to 'apple': " + trie.countWordsEqualTo("apple"));
        System.out.println("Count Words Starting With 'app': " + trie.countWordsStartingWith("app"));
        System.out.println("Erasing word 'apple' from Trie");
        trie.erase("apple");
        System.out.println("Count Words Starting With 'app': " + trie.countWordsStartingWith("app"));
    }
}

