class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 2) {
            return s;
        }

        int bestStart = 0;
        int bestLen = 1;

        for (int i = 0; i < s.length(); i++) {
            // Odd-length palindrome centered at index i
            int len1 = expandFromCenter(s, i, i);
            // Even-length palindrome centered between i and i + 1
            int len2 = expandFromCenter(s, i, i + 1);
            int len = Math.max(len1, len2);

            if (len > bestLen) {
                bestLen = len;
                bestStart = i - (len - 1) / 2;
            }
        }

        return s.substring(bestStart, bestStart + bestLen);
    }

    private int expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // After loop exits, valid palindrome is (left + 1) .. (right - 1)
        return right - left - 1;
    }
}