import java.util.*;
public class RemoveDuplicates {
    public static int duplicates(int[] nums){
        Set<Integer> set = new LinkedHashSet<>();

        for(int num : nums){
            set.add(num);
        }

        int i = 0;
        for(int ar : set){
            nums[i++] = ar;
        }

        return set.size();
    }
}
