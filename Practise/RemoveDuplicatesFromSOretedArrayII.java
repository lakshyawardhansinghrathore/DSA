import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>(); // fixed: was HashMap

        for (int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int index = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int value = entry.getKey();
            int count = Math.min(entry.getValue(), 2);

            for (int j = 0; j < count; j++) {
                nums[index++] = value;
            }
        }
        return index;
    }
} {
    
}
