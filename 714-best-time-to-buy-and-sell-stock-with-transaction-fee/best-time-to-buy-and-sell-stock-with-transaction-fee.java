class Solution {
    public int helper(int idx,int buy,int [] prices, int fee, int [][] dp){
        if(idx == prices.length){
            return 0;
        }
        int profit=0;
        if(buy==1){
            profit=Math.max(-prices[idx]+helper(idx+1,0,prices,fee,dp),
            0+helper(idx+1, 1, prices,fee, dp));
        }
        else{
            profit= Math.max(prices[idx]-fee+ helper(idx+1,1,prices,fee,dp),
            0+helper(idx+1,0,prices,fee,dp));
        }

        return dp[idx][buy]=profit;
    }
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
        // int[][] dp = new int [n][2];
        // for(int [] rows : dp){
        //     Arrays.fill(rows,-1);
        // }
        // return helper(0,1,prices,fee,dp);

        int [][] dp = new int[n+1][2];
        dp[0][0]=0;
        dp[0][1]=0;
        for(int i=n-1;i>=0;i--){
            for(int buy=0;buy<=1;buy++){
                int profit=0;
                if(buy==1){
                    profit=Math.max(-prices[i]+dp[i+1][0],
                    0+dp[i+1][1]);
                }
                else{
                    profit=Math.max(prices[i]-fee+dp[i+1][1],
                    0+dp[i+1][0]);
                }
                dp[i][buy]=profit;
            }
        }

        return dp[0][1];
    }
}