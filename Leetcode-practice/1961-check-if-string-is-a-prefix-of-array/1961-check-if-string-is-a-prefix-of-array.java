class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String w : words) {
            sb.append(w);

            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            if (sb.length() > s.length()) {
                return false;   // overshot, so a whole-word prefix is impossible
            }
        }
        return false;           // ran out of words before reaching s.length()
    }
}