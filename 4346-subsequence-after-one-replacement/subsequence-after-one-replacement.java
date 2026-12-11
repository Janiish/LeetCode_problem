import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        int[] leftEnd = new int[m];
        Arrays.fill(leftEnd, n);
        int j = 0;
        for (int i = 0; i < m && j < n; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < n) {
                leftEnd[i] = j++;
            }
        }

        if (leftEnd[m - 1] < n) {
            return true;
        }

        int[] rightStart = new int[m];
        Arrays.fill(rightStart, -1);
        j = n - 1;
        for (int i = m - 1; i >= 0 && j >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                rightStart[i] = j--;
            }
        }

        for (int k = 0; k < m; k++) {
            int p = (k == 0) ? -1 : leftEnd[k - 1];
            int q = (k == m - 1) ? n : rightStart[k + 1];
            if (p < n && q >= 0 && p + 1 < q) {
                return true;
            }
        }

        return false;
    }
}