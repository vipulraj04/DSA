class Solution {
    public static int reversed(int num){
        int result=0;
        while(num != 0){
            int rem=num%10;
            result=result*10+rem;
            num=num/10;
        }
        return result;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer>st=new HashSet<>();
        for(int it : nums){
            st.add(it);
        }
        for(int it : nums){
            int dReversed=reversed(it);
            if(!st.contains(dReversed)){
                return it;
            }
        }
        return -1;
    }
}