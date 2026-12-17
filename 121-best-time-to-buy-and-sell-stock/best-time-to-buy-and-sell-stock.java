class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int maxProfit=0;
        int minCost=prices[0];
        for(int i=1;i<n;i++){
            int runningCost=prices[i]-minCost;
            minCost=Math.min(minCost,prices[i]);
            maxProfit=Math.max(maxProfit,runningCost);
        }
        return maxProfit;
    }
}