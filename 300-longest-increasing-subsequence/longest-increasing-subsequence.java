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
        // int [][] dp = new int[n][n+1];
        // for(int [] rows : dp){
        //     Arrays.fill(rows,-1);
        // }
        // return helper(0,-1,nums,dp);
        int[][] dp=new int[n+1][n+1];
        for(int i=n-1;i>=0;i--){
            for(int prevIdx=i-1;prevIdx>=-1;prevIdx--){
                int nBuy=dp[i+1][prevIdx+1];
                int buy=Integer.MIN_VALUE;
                if(prevIdx==-1 || nums[prevIdx] < nums[i]){
                    buy=1+dp[i+1][i+1];
                }
                dp[i][prevIdx+1]=Math.max(nBuy,buy);
            }
        }
        //return dp[0][0];
        ArrayList<Integer>res=new ArrayList<>();
        if(n==0){
            return 0;
        }
        res.add(nums[0]);
        for(int i=1;i<n;i++){
            if(nums[i] > res.get(res.size()-1)){
                res.add(nums[i]);
            }
            else{
                int low=0;
                int high=res.size()-1;
                while(low<= high){
                    int mid=low+(high-low)/2;
                    if(res.get(mid) >= nums[i]){
                        high=mid-1;
                    }
                    else{
                        low=mid+1;
                    }
                }
                res.set(low,nums[i]);
            }
        }
        return res.size();
    }
}