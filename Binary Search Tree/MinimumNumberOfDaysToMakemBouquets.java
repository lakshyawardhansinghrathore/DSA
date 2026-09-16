class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if((long) m * k > bloomDay.length) return -1;

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for(int i = 0; i < bloomDay.length; i++){
            low = Math.min(low, bloomDay[i]);
            high = Math.max(high, bloomDay[i]);
        }

        int ans = 0;
        while(low <= high){
            int mid = low + (high - low)/2;

            if(isPossible(bloomDay, mid, m ,k)){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public static boolean isPossible(int arr[], int mid, int m, int k){
        int ans = 0;
        int count = 0;
        for(int i= 0; i < arr.length; i++){
            if(arr[i] <= mid){
                count++;
            }else{
                ans += count / k;
                count = 0;
            }
        }

        ans += count /k;
        if(ans >= m) return true;
        return false;
    }
}