class Solution {
    public String resultingString(String s) {
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(str.length() > 0){
                char top=str.charAt(str.length()-1);
                if(Math.abs(ch-top)==1 || Math.abs(ch-top)==25){
                    str.deleteCharAt(str.length()-1);
                    continue;
                }
            }
            str.append(ch);
        }
        return str.toString();
    }
}