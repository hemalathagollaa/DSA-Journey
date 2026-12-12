class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int sum=0;
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int maximum=0;
        for(int i=0;i<n-1;i++){
            min=Math.min(min,prices[i]);
            if(prices[i]<prices[i+1]){
                sum+=prices[i+1]-prices[i];
            }
            max=Math.max(max,prices[i]-min);
            maximum=Math.max(maximum,sum);
        }return maximum;
    }
}