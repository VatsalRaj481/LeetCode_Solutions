class Solution {
    private Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        // diff ranges from -999 to +999
        memo = new Boolean[n + 1][m + 1][2001];

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Shift diff to make it a valid array index
        int d = diff + 1000;

        if (memo[i][j][d] != null) {
            return memo[i][j][d];
        }

        boolean result = false;

        // Case 1: Process digits in s1
        if (i < s1.length() &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 2: Process digits in s2
        if (!result && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 3: s1 has unmatched characters.
        else if (!result && diff > 0) {

            if (j < s2.length() &&
                !Character.isDigit(s2.charAt(j))) {

                result = dfs(s1, s2, i, j + 1, diff - 1);
            }
        }

        // Case 4: s2 has unmatched characters.
        else if (!result && diff < 0) {

            if (i < s1.length() &&
                !Character.isDigit(s1.charAt(i))) {

                result = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }

        // Case 5: Both are aligned.
        else if (!result && diff == 0) {

            if (i < s1.length() &&
                j < s2.length() &&
                !Character.isDigit(s1.charAt(i)) &&
                !Character.isDigit(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {

                result = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        memo[i][j][d] = result;

        return result;
    }
}
