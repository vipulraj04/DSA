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
        // int[][] dp=new int[n][n];
        // for(int [] rows:dp){
        //     Arrays.fill(rows,-1);
        // }

        // int size=helper(n-1,n-1,s1,s2,dp);
        int[][] dp=new int[n+1][n+1];
        for(int i=0;i<n;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<n;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }

        int size=dp[n][n];
        return n-size;
    }
}