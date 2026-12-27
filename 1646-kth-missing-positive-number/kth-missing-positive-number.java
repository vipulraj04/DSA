class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n=arr.length;
        HashSet<Integer>st=new HashSet<>();
        for(int it: arr){
            st.add(it);
        }
        int count=0;
        for(int i=1;;i++){
            if(!st.contains(i)){
                count++;
            }
            if(count==k){
                return i;
            }
        }
    }
}