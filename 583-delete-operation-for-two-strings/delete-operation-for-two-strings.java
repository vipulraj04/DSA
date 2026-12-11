class Solution {
    public int LCS(int idx1,int idx2,String s1, String s2,int[][] dp){
        if(idx1 < 0 || idx2<0){
            return 0;
        }
        if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
        }
        if(s1.charAt(idx1)==s2.charAt(idx2)){
            return dp[idx1][idx2]= 1+LCS(idx1-1,idx2-1,s1,s2,dp);
        }

        return dp[idx1][idx2]=Math.max(LCS(idx1-1,idx2,s1,s2,dp),LCS(idx1,idx2-1,s1,s2,dp));
    }
    public int minDistance(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        // int[][] dp=new int[n][m];
        // for(int [] rows: dp){
        //     Arrays.fill(rows,-1);
        // }
        // int size=LCS(n-1,m-1,word1,word2,dp);
        // int del=n-size;
        // int add=m-size;
        // return del+add;

        int[][] dp=new int[n+1][m+1];
        for(int i=0;i<n;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<m;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }

        int size=dp[n][m];

        return (m+n-(2*size));
    }
}