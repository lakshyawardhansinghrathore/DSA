class MinimumSizeSubarraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int right = 0;
        int sum = nums[0];   
        int minSize = Integer.MAX_VALUE;

        while (true) {
            if (sum >= target) {
                minSize = Math.min(minSize, right - left + 1);
                sum -= nums[left];
                left++;
            } else {
                right++;
                if (right == nums.length) break;  
                sum += nums[right];
            }
        }

        return minSize == Integer.MAX_VALUE ? 0 : minSize;
    }
}