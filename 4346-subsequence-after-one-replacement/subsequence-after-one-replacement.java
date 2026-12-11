
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Initially, mark positions as impossible
        Arrays.fill(left, m + 1);
        Arrays.fill(right, -1);

        // Find earliest positions for prefixes
        left[0] = 0;
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) break;

            left[i + 1] = j + 1;
            j++;
        }

        // Already a subsequence
        if (left[n] <= m) {
            return true;
        }

        // Find latest positions for suffixes
        right[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) break;

            right[i] = j;
            j--;
        }

        // Try replacing each character once
        for (int k = 0; k < n; k++) {
            if (left[k] < right[k + 1]) {
                return true;
            }
        }

        return false;
    }
}
