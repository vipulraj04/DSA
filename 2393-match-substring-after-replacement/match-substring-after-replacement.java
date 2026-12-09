class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>>mp=new HashMap<>();
        for(char[] it  : mappings){
            mp.putIfAbsent(it[0],new HashSet<>());
            mp.get(it[0]).add(it[1]);
        }
        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=(n-m);i++){
            boolean found=true;
            for(int j=0;j<m;j++){
                char ch=s.charAt(i+j);
                char st=sub.charAt(j);

                if(ch != st){
                    if(!mp.containsKey(st) || 
                    !mp.get(st).contains(ch)){
                        found=false;
                        break;
                    }
                }
            }
            if(found){
                return true;
            }
        }
        return false;
    }
}