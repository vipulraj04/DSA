class Solution {
    public boolean helper(int idx1,int idx2,String s,String p,
    Boolean[][] dp){
        if(idx1 < 0 && idx2 < 0){
            return true;
        }
        if(idx1 >= 0 && idx2 <0){
            return false;
        }
        if(idx1 <0 && idx2 >= 0){
            for(int i=0;i<= idx2;i++){
                if(p.charAt(i)!='*'){
                    return false;
                }
            }
            return true;
        }
        if(dp[idx1][idx2]!=null){
            return dp[idx1][idx2];
        }
        if(s.charAt(idx1) == p.charAt(idx2) || p.charAt(idx2)=='?'){
            dp[idx1][idx2]=helper(idx1-1,idx2-1,s,p,dp);
        }
        else if(p.charAt(idx2)=='*'){
            dp[idx1][idx2]=helper(idx1-1,idx2,s,p,dp) || helper(idx1,idx2-1,s,p,dp);
        }
        else{
            dp[idx1][idx2]=false;
        }

        return dp[idx1][idx2];
    }
    public boolean isMatch(String s, String p) {
       int n=s.length();
       int m=p.length();

       Boolean[][] dp=new Boolean[n][m];

       return helper(n-1,m-1,s,p,dp);

    }
}