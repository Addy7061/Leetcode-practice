class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length, count = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') continue;

            // left pe bucket already hai
            if (i > 0 && s[i - 1] == 'B') continue;

            // pehle right try karo
            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B';
                count++;
            }
            // warna left
            else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';
                count++;
            }
            // dono side blocked
            else {
                return -1;
            }
        }
        return count;
    }
}