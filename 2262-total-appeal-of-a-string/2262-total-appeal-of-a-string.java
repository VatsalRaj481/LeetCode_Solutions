class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        long total = 0;
        long endingAppeal = 0;
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            endingAppeal += i - lastSeen[ch];
            total += endingAppeal;
            lastSeen[ch] = i;
        }
        return total;
    }
}