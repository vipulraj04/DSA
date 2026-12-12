class Solution {
    public int helperLCS(int idx1,int idx2,String word1,
    String word2,int[][]dp){
        if(idx1 < 0){
            return idx2+1;
        }
        if(idx2 < 0){
            return idx1+1;
        }
        if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
        }
        if(word1.charAt(idx1)==word2.charAt(idx2)){
            return dp[idx1][idx2]=0+helperLCS(idx1-1,idx2-1,word1,word2,dp);
        }

        return dp[idx1][idx2]=1+Math.min(helperLCS(idx1-1,idx2,word1,word2,dp),
        Math.min(helperLCS(idx1,idx2-1,word1,word2,dp),
        helperLCS(idx1-1,idx2-1,word1,word2,dp)));
    }
    public int minDistance(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        int [][] dp=new int[n][m];
        for(int [] rows : dp){
            Arrays.fill(rows,-1);
        }
        return helperLCS(n-1,m-1,word1,word2,dp);
    }
}