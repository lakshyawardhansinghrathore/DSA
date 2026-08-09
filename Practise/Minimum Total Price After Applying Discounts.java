class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);

        int left = prices.length - 1;
        int right = discounts.length - 1;
        double answer = 0.0;

        while(left >= 0 && right >= 0){
            double discount = prices[left] * (100 - discounts[right]) / 100.0;
            answer += discount;
            left--;
            right--;
        }

        while(left >= 0){
            answer += prices[left];
            left--;
        }

        return answer;
        
    }
}