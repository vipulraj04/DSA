class Solution {
    public int LCS(int idx1,int idx2,String s1,String s2,int[][] dp){
        if(idx1 < 0 || idx2< 0){
            return 0;
        }
        if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
        }
        if(s1.charAt(idx1)==s2.charAt(idx2)){
            return dp[idx1][idx2]=1+LCS(idx1-1,idx2-1,s1,s2,dp);
        }

        return dp[idx1][idx2]=Math.max(LCS(idx1-1,idx2,s1,s2,dp),
        LCS(idx1,idx2-1,s1,s2,dp));
    }
    public int longestPalindromeSubseq(String s1) {
        String s2= new StringBuilder(s1).reverse().toString();
        int n=s1.length();
        int[][] dp=new int[n][n];
        for(int [] rows : dp){
            Arrays.fill(rows,-1);
        }
        return LCS(n-1,n-1,s1,s2,dp);
    }
}