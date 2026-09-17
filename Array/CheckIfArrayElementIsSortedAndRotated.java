public class CheckIfArrayElementIsSortedAndRotated {
    public boolean check(int[] nums) {
        int count = 0;
        int n = nums.length;

        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[i - 1]) {
                count++;
            }
        }
        // Also check the last element with the first element
        if (nums[n - 1] > nums[0]) {
            count++;
        }

        return count <= 1;
    }
}