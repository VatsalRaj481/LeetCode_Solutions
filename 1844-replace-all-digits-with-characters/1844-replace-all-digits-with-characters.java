class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i=1;i<sb.length();i++){
            if(Character.isDigit(sb.charAt(i))){
                sb.setCharAt(i,(char)(sb.charAt(i-1)+sb.charAt(i)-'0'));
            }
        }
        return sb.toString();
    }
}