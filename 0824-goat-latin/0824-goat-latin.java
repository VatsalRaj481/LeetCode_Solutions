class Solution {
    public String toGoatLatin(String sentence) {
        String[] words = sentence.split(" ");
        for(int i=0;i<words.length;i++){
            StringBuilder word = new StringBuilder(words[i]);
            char c = Character.toLowerCase(word.charAt(0));
            if(c=='a' ||c=='e' ||c=='i' ||c=='o' ||c=='u'){
                word.append("ma");
            }
            else{
                char ch = word.charAt(0);
                word.deleteCharAt(0);
                word.append(ch);
                word.append("ma");
            }
            for(int j=0;j<i+1;j++){
                word.append("a");
            }
            words[i]=word.toString();
        }
        return String.join(" ",words).trim();
    }
}