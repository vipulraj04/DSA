class Solution {
    public int helper(int idx,int buy,int[] prices,int[][] dp){
        if(idx == prices.length){
            return 0;
        }
        if(dp[idx][buy]!=-1){
            return dp[idx][buy];
        }

        int profit=0;

        if(buy==1){
            profit=Math.max(-prices[idx]+helper(idx+1,0,prices,dp),
            0+helper(idx+1,1,prices,dp));
        }
        else{
            profit=Math.max(prices[idx]+helper(idx+1,1,prices,dp),
            0+helper(idx+1,0,prices,dp));
        }
        return dp[idx][buy]= profit;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        //int[][] dp = new int[n][2];
        // for(int [] rows : dp){
        //     Arrays.fill(rows,-1);
        // }

        // return helper(0,1,prices,dp);

        int[][] dp = new int[n+1][2];
        dp[0][0]=0;
        dp[0][1]=0;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<=1;j++){
                int profit=0;
                if(j==1){
                    profit+=Math.max(-prices[i]+dp[i+1][0],
                    0+dp[i+1][1]);
                }
                else{
                    profit+=Math.max(prices[i]+dp[i+1][1],
                    0+dp[i+1][0]);
                }

                dp[i][j]=profit;
            }
        }

        return dp[0][1];

    }
}