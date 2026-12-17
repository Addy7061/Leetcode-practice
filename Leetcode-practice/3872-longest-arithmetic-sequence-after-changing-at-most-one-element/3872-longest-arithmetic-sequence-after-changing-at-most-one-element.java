class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];
        java.util.Arrays.fill(L, 1);
        java.util.Arrays.fill(R, 1);

        L[1] = 2;
        for (int i = 2; i < n; i++) {
            L[i] = (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) ? L[i - 1] + 1 : 2;
        }

        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            R[i] = (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) ? R[i + 1] + 1 : 2;
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            // change nums[i] to extend the run ending at i-1
            if (i > 0) ans = Math.max(ans, L[i - 1] + 1);

            // change nums[i] to extend the run starting at i+1
            if (i < n - 1) ans = Math.max(ans, R[i + 1] + 1);

            // change nums[i] to bridge both sides
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int left = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                    int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }
        return Math.min(ans, n);
    }
}