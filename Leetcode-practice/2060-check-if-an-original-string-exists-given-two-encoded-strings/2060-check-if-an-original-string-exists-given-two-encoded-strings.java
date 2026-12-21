class Solution {
    private char[] a, b;
    private boolean[][][] seen;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        seen = new boolean[a.length + 1][b.length + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int d) {   // d = s1 ki length - s2 ki length
        int n = a.length, m = b.length;
        if (i == n && j == m) return d == 0;
        if (seen[i][j][d + 1000]) return false;
        seen[i][j][d + 1000] = true;

        if (i < n && Character.isDigit(a[i])) {
            for (int k = i, num = 0; k < n && Character.isDigit(a[k]); k++) {
                num = num * 10 + (a[k] - '0');
                if (dfs(k + 1, j, d + num)) return true;
            }
        } else if (j < m && Character.isDigit(b[j])) {
            for (int k = j, num = 0; k < m && Character.isDigit(b[k]); k++) {
                num = num * 10 + (b[k] - '0');
                if (dfs(i, k + 1, d - num)) return true;
            }
        } else if (d > 0) {
            return j < m && dfs(i, j + 1, d - 1);
        } else if (d < 0) {
            return i < n && dfs(i + 1, j, d + 1);
        } else {
            return i < n && j < m && a[i] == b[j] && dfs(i + 1, j + 1, 0);
        }
        return false;
    }
}