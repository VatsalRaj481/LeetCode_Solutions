class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(char c:s.toCharArray()){
            int n=sb.length();
            if(n>0){
                char top = sb.charAt(n-1);
                if(Math.abs(top-c)==1 || Math.abs(top-c)==25){
                    sb.deleteCharAt(n-1);
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
}