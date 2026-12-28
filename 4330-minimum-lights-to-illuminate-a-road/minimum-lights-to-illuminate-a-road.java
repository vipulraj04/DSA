class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                int v=lights[i];
                diff[Math.max(0,i-v)]++;
                diff[Math.min(n,i+v+1)]--;
            }
        }
        int [] prefixSum=new int[n+1];
        prefixSum[0]=diff[0];
        for(int i=1;i<=n;i++){
            prefixSum[i]=prefixSum[i-1]+diff[i];
        }

        int ans=0;
        for(int i=0;i<n;){
            if(prefixSum[i]!=0){
                i++;
            }
            else{
                ans++;
                i+=3;
            }
        }

        return ans;
    }
}