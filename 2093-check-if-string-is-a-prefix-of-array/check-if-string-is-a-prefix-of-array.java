class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String temp="";
        for(String it : words){
            temp+=it;

            if(temp.equals(s)){
                return true;
            }
        }
        return false;
    }
}