class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int max = 0;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right] == 0 && k > 0) {
                k--;
            }
            else if (nums[right] == 0 && k == 0) {
                while (nums[left] != 0) {
                    left++;
                }
                left++;
            }

            int count = right - left + 1;
            max = Math.max(count, max);
        }

        return max;
    }
}