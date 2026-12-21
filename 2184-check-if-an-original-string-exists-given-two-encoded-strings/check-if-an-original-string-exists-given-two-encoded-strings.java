class Solution {
    private String s1, s2;
    private int n, m;
    private Boolean[][][] memo;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();
        memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    // diff = (original chars accounted for by s1) - (chars accounted for by s2)
    // diff > 0: s1 is ahead, s2 must catch up
    // diff < 0: s2 is ahead, s1 must catch up
    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (memo[i][j][diff + OFFSET] != null) return memo[i][j][diff + OFFSET];

        boolean res = false;

        if (diff == 0) {
            // both pointing at letters: they must match
            if (i < n && j < m && isLetter(s1.charAt(i)) && isLetter(s2.charAt(j))) {
                if (s1.charAt(i) == s2.charAt(j)) res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            // s1 has unmatched wildcard chars; a letter in s2 consumes one
            if (j < m && isLetter(s2.charAt(j))) res = dfs(i, j + 1, diff - 1);
        } else {
            // s2 has unmatched wildcard chars; a letter in s1 consumes one
            if (i < n && isLetter(s1.charAt(i))) res = dfs(i + 1, j, diff + 1);
        }

        // read a number from s1 (only when s1 isn't already ahead)
        if (!res && diff <= 0 && i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) { res = true; break; }
            }
        }

        // read a number from s2 (only when s2 isn't already ahead)
        if (!res && diff >= 0 && j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) { res = true; break; }
            }
        }

        return memo[i][j][diff + OFFSET] = res;
    }

    private boolean isLetter(char c) {
        return c >= 'a' && c <= 'z';
    }
}