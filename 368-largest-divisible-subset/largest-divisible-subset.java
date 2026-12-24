class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int [][] dp = new int[n+1][n+1];
        for(int i=n-1;i>=0;i--){
            for(int prev=i-1;prev>=-1;prev--){
                int nBuy=dp[i+1][prev+1];
                int buy=Integer.MIN_VALUE;
                if(prev==-1 || nums[i]%nums[prev]==0){
                    buy=1+dp[i+1][i+1];
                }

                dp[i][prev+1]=Math.max(buy,nBuy);
            }
        }
        int prev=-1;
        List<Integer>res=new ArrayList<>();
        for(int i=0;i<n;i++){
            int nBuy=dp[i+1][prev+1];
            int buy=Integer.MIN_VALUE;
            if(prev==-1 || nums[i]% nums[prev]==0){
                buy=1+dp[i+1][i+1];
            }
            if(buy >= nBuy){
                res.add(nums[i]);
                prev=i;
            }
        }
        return res;
    }
}