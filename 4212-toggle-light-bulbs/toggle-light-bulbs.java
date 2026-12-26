class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        for(int it : bulbs){
            if(freq[it] == 1){
                freq[it]=0;
            }
            else{
                freq[it]=1;
            }
        }
        List<Integer>res= new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(freq[i]==1){
                res.add(i);
            }
        }
        return res;
    }
}