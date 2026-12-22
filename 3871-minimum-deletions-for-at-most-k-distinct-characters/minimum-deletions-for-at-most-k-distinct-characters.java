class Solution {
    public int minDeletion(String s, int k) {
        int[] freq= new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }

        ArrayList<Integer> arr= new ArrayList<>();
        for(int it : freq){
            if(it != 0){
                arr.add(it);
            }
        }

        Collections.sort(arr);
        int n=arr.size()-k;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr.get(i);
        }
        return sum;
    }
}