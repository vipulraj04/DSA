class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer>mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }

        for(int [] it : operations){
            int idx=mp.remove(it[0]);
            mp.put(it[1],idx);

            nums[idx]=it[1];
        }
        return nums;
    }
}