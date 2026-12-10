class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer>mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }

        for(int [] it : operations){
            int oldVal=it[0];
            int newVal=it[1];

            if(mp.containsKey(oldVal)){
                int idx=mp.get(oldVal);

                mp.remove(oldVal);
                mp.put(newVal,idx);
            }
        }
        for(Map.Entry<Integer,Integer>entry : mp.entrySet()){
            int key=entry.getKey();
            int idx=entry.getValue();

            nums[idx]=key;
        }

        return nums;
    }
}