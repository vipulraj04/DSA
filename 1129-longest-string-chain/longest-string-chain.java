class Solution {
    public boolean isValid(String s1, String s2){
        int n=s1.length();
        int m=s2.length();

        if(m != n+1){
            return false;
        }
        int i=0;
        int j=0;
        while(i < n && j<m){
            if(s1.charAt(i)==s2.charAt(j)){
                i++;
            }
            j++;
        }
        return i==s1.length();
    }
    public int helper(int idx,int prev,String[] words,int[][] dp){
        if(idx==words.length){
            return 0;
        }
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int nTake=helper(idx+1,prev,words,dp);
        int take=Integer.MIN_VALUE;
        if(prev==-1 || isValid(words[prev],words[idx])){
            take=1+helper(idx+1,idx,words,dp);
        }

        return dp[idx][prev+1]=Math.max(nTake,take);
    }
    public int longestStrChain(String[] words) {
        Arrays.sort(words,(a,b)-> a.length()- b.length() );
        int n=words.length;
        // int dp[][] = new int[n][n+1];
        // for(int [] rows : dp){
        //     Arrays.fill(rows,-1);
        // }
        // return helper(0,-1,words,dp); 
        int [][]dp = new int[n+1][n+1];
        for(int i=n-1;i>=0;i--){
            for(int prev=i-1;prev>=-1;prev--){
                int nBuy=dp[i+1][prev+1];
                int buy=Integer.MIN_VALUE;
                if(prev==-1 || isValid(words[prev],words[i])){
                    buy=1+dp[i+1][i+1];
                }
                dp[i][prev+1]=Math.max(nBuy,buy);
            }
        }
        return dp[0][0];
    }
}