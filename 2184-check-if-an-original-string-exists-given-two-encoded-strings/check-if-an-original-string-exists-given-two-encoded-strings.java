import java.util.*;

class Solution {

    private String s1, s2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        memo = new Boolean[s1.length() + 1]
                       [s2.length() + 1][2001];

        return dfs(0, 0, 1000);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (memo[i][j][diff] != null) {
            return memo[i][j][diff];
        }

        int balance = diff - 1000;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int p = i; p < s1.length()
                    && p < i + 3
                    && Character.isDigit(s1.charAt(p)); p++) {

                num = num * 10 + s1.charAt(p) - '0';

                if (dfs(p + 1, j, diff + num)) {
                    return memo[i][j][diff] = true;
                }
            }
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int p = j; p < s2.length()
                    && p < j + 3
                    && Character.isDigit(s2.charAt(p)); p++) {

                num = num * 10 + s2.charAt(p) - '0';

                if (dfs(i, p + 1, diff - num)) {
                    return memo[i][j][diff] = true;
                }
            }
        }

        if (i < s1.length()
                && Character.isLetter(s1.charAt(i))
                && balance < 0) {

            if (dfs(i + 1, j, diff + 1)) {
                return memo[i][j][diff] = true;
            }
        }

        if (j < s2.length()
                && Character.isLetter(s2.charAt(j))
                && balance > 0) {

            if (dfs(i, j + 1, diff - 1)) {
                return memo[i][j][diff] = true;
            }
        }

        if (i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)
                && balance == 0) {

            if (dfs(i + 1, j + 1, diff)) {
                return memo[i][j][diff] = true;
            }
        }

        return memo[i][j][diff] = false;
    }
}
