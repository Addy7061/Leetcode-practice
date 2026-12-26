class Solution {
    public int numDecodings(String s) {
        if (s.charAt(0) == '0') return 0;

        int prev2 = 1;   // dp[i-2]
        int prev1 = 1;   // dp[i-1]

        for (int i = 1; i < s.length(); i++) {
            int curr = 0;
            int one = s.charAt(i) - '0';
            int two = (s.charAt(i - 1) - '0') * 10 + one;

            if (one != 0) curr += prev1;
            if (two >= 10 && two <= 26) curr += prev2;

            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}