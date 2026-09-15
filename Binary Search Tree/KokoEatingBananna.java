// Brute force Way -> Getting TLE
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < piles.length; i++) {
            max = Math.max(piles[i], max);
        }

        for(int i = 1; i <= max; i++) {

            long val = 0;

            for(int j = 0; j < piles.length; j++) {
                val += (int)Math.ceil((double)piles[j] / i);
            }

            if(val <= h)
                return i;
        }

        return -1;
    }
}


// Binary Search -
class Solution1 {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end = 0;
        int ans = 0;

        for(int i = 0; i < piles.length; i++){
            end = Math.max(piles[i], end);
        }

        while(start <= end){
            int mid = start + (end - start)/2;
            if(findDiv(piles, mid, h)){
                ans = mid;
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }
        return ans;
    }
    public boolean findDiv(int piles[] , int mid, int h){
        long sum = 0;
        for(int i = 0; i < piles.length; i++){
            sum += Math.ceil((double) piles[i] / mid);
        }
        if(sum <= h){
            return true;
        }
        return false;
    }
}