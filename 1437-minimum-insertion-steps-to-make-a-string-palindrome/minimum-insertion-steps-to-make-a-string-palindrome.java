class Solution {
    public int helper(int idx1,int idx2,String s1,String s2,int[][] dp){
        if(idx1<0 || idx2 < 0){
            return 0;
        }
        if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
        }
        if(s1.charAt(idx1) == s2.charAt(idx2)){
            return dp[idx1][idx2]=1+helper(idx1-1,idx2-1,s1,s2,dp);
        }
        return dp[idx1][idx2]=Math.max(helper(idx1-1,idx2,s1,s2,dp),helper(idx1,idx2-1,s1,s2,dp));
    }
    public int minInsertions(String s1) {
        int n=s1.length();
        String s2=new StringBuilder(s1).reverse().toString();
        int[][] dp=new int[n][n];
        for(int [] rows:dp){
            Arrays.fill(rows,-1);
        }

        int size=helper(n-1,n-1,s1,s2,dp);

        return n-size;
    }
}