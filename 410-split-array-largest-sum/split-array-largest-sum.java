class Solution {
    public int getMax(int [] nums){
        int res=Integer.MIN_VALUE;
        for(int it: nums){
            res=Math.max(res,it);
        }
        return res;
    }
    public boolean canFit(long mid,int[] nums,int k){
        int res=1;
        long sum=0;
        for(int it : nums){
            if(sum + it <= mid){
                sum+=it;
            }
            else{
                res++;
                sum=it;
            }
        }
        return res <= k;
    }
    public int splitArray(int[] nums, int k) {
        long low=getMax(nums);
        long sum=0;
        for(int it: nums){
            sum+=it;
        }
        long high=sum;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(canFit(mid,nums,k)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return (int)low;
    }
}