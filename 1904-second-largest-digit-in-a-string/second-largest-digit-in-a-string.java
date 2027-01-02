class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int largest=-1;
        int sLargest=-1;

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int digit=ch-'0';
                if(digit > largest){
                    sLargest=largest;
                    largest=digit;
                }
                else if(largest > digit && digit > sLargest){
                    sLargest=digit;
                }
            }
        }
        return sLargest;
    }
}