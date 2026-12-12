class Solution {
    int a=100000;
    int b=-100000;
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long firstMax=(long)nums[0]*nums[1];
        if(firstMax < 0){
            firstMax*=b;
        }
        else{
            firstMax*=a;
        }

        long lastMax=(long)nums[n-1]*nums[n-2];
        if(lastMax < 0){
            lastMax*=b;
        }
        else{
            lastMax*=a;
        }
        long thirdMax=(long) nums[0]*nums[n-1];
        if(thirdMax < 0){
            thirdMax*=b;
        }
        else{
            thirdMax*=a;
        }

        return Math.max(firstMax,Math.max(thirdMax,lastMax));
    }
}