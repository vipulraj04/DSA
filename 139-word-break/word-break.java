class Solution {
    public boolean helper(int idx,String s,HashSet<String>st,
    Boolean[] dp){
        if(idx < 0){
            return true;
        }
        if(dp[idx]!=null){
            return dp[idx];
        }
        for(int i=idx;i>=0;i--){
            String temp=s.substring(i,idx+1);

            if(st.contains(temp) && helper(i-1,s,st,dp)){
                return dp[idx]=true;
            }
        }
        return dp[idx]=false;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String>st=new HashSet<>(wordDict);
        int n=s.length();

        // Boolean [] dp=new Boolean[n];

        // return helper(n-1,s,st,dp);
        boolean [] dp =new boolean[n+1];
        dp[0]=true;
        for(int i=1;i<=n;i++){
            for(int j=0;j<=i;j++){
                String temp=s.substring(j,i);
                if(st.contains(temp) && dp[j]){
                    dp[i]=true;
                    //break;
                }
            }
        }
        return dp[n];
    }
}