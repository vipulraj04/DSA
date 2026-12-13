class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder str=new StringBuilder(s);
        for(int i=1;i<n;i+=2){
            char ShiftedOne=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
            str.setCharAt(i,ShiftedOne);
        }
        return str.toString();
    }
}