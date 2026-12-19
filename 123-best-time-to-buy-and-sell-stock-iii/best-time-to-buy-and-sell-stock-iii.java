class Solution {
    public int helper(int idx,int buy,int cap,int[] prices, int [][][] dp){
        if(cap==0){
            return 0;
        }
        if(idx==prices.length){
            return 0;
        }
        if(dp[idx][buy][cap]!=-1){
            return dp[idx][buy][cap];
        }

        int profit=0;
        if(buy==1){
            profit=Math.max(-prices[idx]+helper(idx+1,0,cap,prices,dp),
            0+helper(idx+1,1,cap,prices,dp));
        }
        else{
            profit=Math.max(prices[idx]+helper(idx+1,1,cap-1,prices,dp),
            0+helper(idx+1,0,cap,prices,dp));
        }

        return dp[idx][buy][cap]=profit;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        // int [][][] dp = new int[n][2][3];
        // for(int [][] rows : dp){
        //     for(int [] cols : rows){
        //         Arrays.fill(cols,-1);
        //     }
        // }
        // return helper(0,1,2,prices,dp);

        int[][][] dp = new int[n+1][2][3];

        for(int i=0;i<=n-1;i++){
            for(int buy=0;buy<2;buy++){
                dp[i][buy][0]=0;
            }
        }
        for(int buy=0;buy<2;buy++){
            for(int cap=0;cap<3;cap++){
                dp[n][buy][cap]=0;
            }
        }

        for(int i=n-1;i>=0;i--){
            for(int buy=0;buy<2;buy++){
                for(int cap=1;cap<3;cap++){
                    int profit=0;
                    if(buy==1){
                        profit=Math.max(-prices[i]+dp[i+1][0][cap],
                        0+dp[i+1][1][cap]);
                    }
                    else{
                        profit=Math.max(prices[i]+dp[i+1][1][cap-1],
                        0+dp[i+1][0][cap]);
                    }
                    dp[i][buy][cap]=profit;
                }
            }
        }
        return dp[0][1][2];
    }
}