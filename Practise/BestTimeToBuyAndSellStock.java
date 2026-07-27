public class BestTimeToBuyAndSellStock {
    
}
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int left = 0;
        int ans = 0;
        for(int right = 1; right < n; right++){
            int dif = prices[right] - prices[left];
            ans = Math.max(dif, ans);
            if(prices[right] < prices[left]){
                left = right;
            }
        }
        return ans;
    }
}
