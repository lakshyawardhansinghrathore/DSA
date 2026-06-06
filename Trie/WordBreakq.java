public class WordBreakq {

    static class Node{
        Node children[] = new Node[26];
        boolean eow;

        public Node(){
            for(int i = 0; i < 26; i++){
                children[i] = null;
            }
        }

    }

    public static Node root = new Node();

    public static boolean search(String key){
        int idx = 0;
        int level = 0 ;
        int len = key.length();

        Node curr = root;
        for(; level < len; level++){
            idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null){
                return false;
            }
            curr = curr.children[idx];
        }
        return curr.eow == true;

    }

    public static boolean wordBreak(String key){
        int len = key.length();

        if(len == 0){
            return true;
        }

        for(int i = 1; i < len; i++){
            if(search(key.substring(0,i)) && wordBreak(key.substring(i))){
                return true;
            }
        }
        return false;
    } 
    
    

   public static void main(String args[]) {
       

       
   }

}
