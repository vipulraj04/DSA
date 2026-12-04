class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int i=0;
        int j=n-1;
        while(i<=j){
            char ch=s.charAt(i);
            char ch2=s.charAt(n-i-1);
            if(ch==ch2){
                return i;
            }
            i++;
            j--;
        }
        return -1;
    }
}