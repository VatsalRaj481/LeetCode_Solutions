class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        if (words.length == 0) {
            return new ArrayList<>();
        }
        Map<String, Integer> frequency = new HashMap<>();
        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }
        int wordLen = words[0].length();
        int wordCount = words.length;
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < wordLen; i++) {
            int left = i, right = i, count = 0;
            Map<String, Integer> current = new HashMap<>();
            while (right + wordLen <= s.length()) {
                String word = s.substring(right, right + wordLen);
                right += wordLen;
                if (frequency.containsKey(word)) {
                    current.put(word, current.getOrDefault(word, 0) + 1);
                    count++;
                    while (current.get(word) > frequency.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        current.put(leftWord, current.get(leftWord) - 1);
                        left += wordLen;
                        count--;
                    }
                    if (count == wordCount) {
                        result.add(left);
                        String leftWord = s.substring(left, left + wordLen);
                        current.put(leftWord, current.get(leftWord) - 1);
                        left += wordLen;
                        count--;
                    }
                } else {
                    current.clear();
                    count = 0;
                    left = right;
                }
            }
        }
        return result;
    }
}