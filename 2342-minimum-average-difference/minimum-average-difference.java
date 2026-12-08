class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long totalSum=0;
        for(int it: nums){
            totalSum+=it;
        }
        long prefix=0;
        int index=0;
        long smalliest=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            long prefixAverage=prefix/(i+1);
            
            long picheKaAverage=0;
            if(i!=n-1){
                picheKaAverage=(totalSum-prefix)/(n-i-1);
            }

            long mainDifference=Math.abs(prefixAverage-picheKaAverage);

            if(mainDifference < smalliest){
                smalliest=mainDifference;
                index=i;
            }
        }
        return index;
    }
}