class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0, max2 = 0; // top two absolute values

        for (int num : nums) {
            long a = Math.abs((long) num);
            if (a >= max1) {
                max2 = max1;
                max1 = a;
            } else if (a > max2) {
                max2 = a;
            }
        }

        return max1 * max2 * 100000L;
    }
}