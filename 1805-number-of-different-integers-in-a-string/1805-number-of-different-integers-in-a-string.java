class Solution {
    public int numDifferentIntegers(String word) {
        Set<String> set = new HashSet<>();
        int i=0;
        while(i<word.length()){
            if(Character.isDigit(word.charAt(i))){
                StringBuilder sb = new StringBuilder();
                while(i<word.length() && Character.isDigit(word.charAt(i))){
                    sb.append(word.charAt(i));
                    i++;
                }
                int j=0;
                while(j<sb.length()-1 && sb.charAt(j)=='0'){
                    j++;
                }
                set.add(sb.substring(j));
            }
            else{
                i++;
            }
        }
        return set.size();
    }
}