class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(); // stack ki tarah use hoga

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int len = sb.length();

            if (len > 0) {
                char top = sb.charAt(len - 1);
                int diff = Math.abs(top - c);

                // consecutive ya circular (a-z) pair
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(len - 1); // pop
                    continue;
                }
            }
            sb.append(c); // push
        }

        return sb.toString();
    }
}