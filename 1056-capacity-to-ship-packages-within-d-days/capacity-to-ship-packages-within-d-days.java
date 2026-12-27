class Solution {
    public int getMax(int[] weights){
    int max = 0;

    for(int it : weights){
        max = Math.max(max, it);
    }

    return max;
}
    public boolean canFit(int [] weights,long mid,int days){
        long sum=0;
        int count=1;
        for(int it : weights){
            sum+=it;

            if(sum > mid){
                count++;
                sum=it;
            }
        }
        return count <=days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int sum=0;
        for(int it : weights){
            sum+=it;
        }
        long low=getMax(weights);
        long high=sum;
        while(low<= high){
            long mid=low+(high-low)/2;
            if(canFit(weights,mid,days)){
                high=mid-1;
            }
            else
            low=mid+1;
        }
        return (int)low;
    }
}