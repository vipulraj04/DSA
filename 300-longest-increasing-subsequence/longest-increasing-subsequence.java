class Solution {
    public int helper(int idx,int prev,int [] nums,int[][]dp){
        if(idx==nums.length){
            return 0;
        }
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int nTake=helper(idx+1,prev,nums,dp);
        int take=Integer.MIN_VALUE;
        if(prev==-1 || nums[prev]< nums[idx]){
            take=1+helper(idx+1,idx,nums,dp);
        }

        return dp[idx][prev+1]=Math.max(take,nTake);
    }
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int [][] dp = new int[n][n+1];
        for(int [] rows : dp){
            Arrays.fill(rows,-1);
        }
        return helper(0,-1,nums,dp);
    }
}