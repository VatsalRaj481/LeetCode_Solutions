class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean [][] reachable = new boolean[128][128];
        for(int i=0;i<128;i++){
            reachable[i][i]=true;
        }
        for(char[] mapping:mappings){
            reachable[mapping[0]][mapping[1]]=true;
        }
        int m = s.length();
        int n = sub.length();
        for(int i=0;i<=m-n;i++){
            boolean match = true;
            for(int j=0;j<n;j++){
                char a = sub.charAt(j);
                char b = s.charAt(i+j);
                if(!reachable[a][b]){
                    match=false;
                    break;
                }
            }
            if(match){
                return true;
            }
        }
        return false;
    }
}