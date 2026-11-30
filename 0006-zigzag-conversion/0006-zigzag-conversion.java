class Solution {
    public String convert(String s, int numRows) {
        int n = s.length();
        if (numRows == 1 || numRows >= n) {
            return s;
        }

        StringBuilder result = new StringBuilder(n);
        int cycle = 2 * (numRows - 1);

        for (int row = 0; row < numRows; row++) {
            for (int i = row; i < n; i += cycle) {
                result.append(s.charAt(i));
                if (row > 0 && row < numRows - 1) {
                    int diag = i + cycle - 2 * row;
                    if (diag < n) {
                        result.append(s.charAt(diag));
                    }
                }
            }
        }

        return result.toString();
    }
}
