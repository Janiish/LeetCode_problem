class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int n = s.length();

        for (String word : words) {
            if (idx + word.length() > n) {
                return false;
            }
            for (int j = 0; j < word.length(); j++) {
                if (s.charAt(idx++) != word.charAt(j)) {
                    return false;
                }
            }
            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}