class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] prefixEnd = new int[n];
        int[] suffixStart = new int[n];

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                prefixEnd[i] = m;
            } else {
                prefixEnd[i] = j;
                j++;
            }
        }

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                suffixStart[i] = -1;
            } else {
                suffixStart[i] = j;
                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            int before = (i == 0) ? -1 : prefixEnd[i - 1];
            int after = (i == n - 1) ? m : suffixStart[i + 1];

            if (before + 1 < after) {
                return true;
            }
        }

        return false;
    }
}
