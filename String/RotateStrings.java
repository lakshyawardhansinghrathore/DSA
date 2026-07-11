public class RotateStrings {
    public static boolean containString(String s, String goal){
        if(s.length() != goal.length()){
            return false;
        }
        return (s + s).contains(goal);
    }
}
