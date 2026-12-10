class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length(),j=0;
        int[] answer = new int[n];
        int[] occur = new int[n];
        for(int i=0;i<n;i++){
            if(c==s.charAt(i)){
                occur[j]=i;
                j++;
            }
        }
        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            for(int k=0;k<j;k++){
                min=Math.min(min,Math.abs(i-occur[k]));
            }
            answer[i]=min;
        }
        return answer;
    }
}