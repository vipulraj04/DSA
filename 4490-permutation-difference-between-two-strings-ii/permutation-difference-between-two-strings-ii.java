class Solution {
    public long findPermutationDifference(String s, String t) {
        ArrayList<Integer>[] posS=new ArrayList[26];
        ArrayList<Integer>[] posT=new ArrayList[26];
        int n=s.length();

        for(int i=0;i<26;i++){
            posS[i]=new ArrayList<>();
            posT[i]=new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            posS[s.charAt(i)-'a'].add(i);
            posT[t.charAt(i)-'a'].add(i);
        }

        long ans=0;
        for(int i=0;i<26;i++){
            for(int j=0;j<posS[i].size();j++){
                ans+=Math.abs(posS[i].get(j)-posT[i].get(j));
            }
        }
        return ans;
    }
}