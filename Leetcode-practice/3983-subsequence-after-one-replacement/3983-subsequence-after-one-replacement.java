class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int INF = m + 1;

        int[] pre = new int[n + 1];
        java.util.Arrays.fill(pre, INF);
        pre[0] = 0;
        int j = 0;
        for (int k = 0; k < m && j < n; k++) {
            if (t.charAt(k) == s.charAt(j)) {
                pre[j + 1] = k + 1;
                j++;
            }
        }

        if (pre[n] <= m) return true; // already a subsequence

        int[] suf = new int[n + 1];
        java.util.Arrays.fill(suf, -1);
        suf[n] = m;
        j = n - 1;
        for (int k = m - 1; k >= 0 && j >= 0; k--) {
            if (t.charAt(k) == s.charAt(j)) {
                suf[j] = k;
                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            if (pre[i] <= m && suf[i + 1] != -1 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}