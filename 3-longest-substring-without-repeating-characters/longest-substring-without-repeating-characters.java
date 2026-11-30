import java.util.HashMap;
import java.util.Map;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            // If character was seen within the current window, move left pointer
            if (lastSeen.containsKey(currentChar)) {
                left = Math.max(left, lastSeen.get(currentChar) + 1);
            }

            // Update the latest index of the character
            lastSeen.put(currentChar, right);

            // Calculate window size and update maximum
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}