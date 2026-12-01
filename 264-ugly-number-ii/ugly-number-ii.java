class Solution {
    public int nthUglyNumber(int n) {
        int [] result=new int[n+1];
        int p2,p3,p5;
        p2=p3=p5=1;
        result[1]=1;
        for(int i=2;i<=n;i++){
            int minUgly2=result[p2]*2;
            int minUgly3=result[p3]*3;
            int minUgly5=result[p5]*5;
            
            int minUgly=Math.min(minUgly2,Math.min(minUgly3,minUgly5));

            result[i]=minUgly;

            if(minUgly==minUgly2){
                p2++;
            }
            if(minUgly==minUgly3){
                p3++;
            }
            if(minUgly==minUgly5){
                p5++;
            }
        }
        return result[n];
    }
}