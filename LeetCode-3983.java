// 3983. Subsequence After One Replacement
// https://leetcode.com/problems/subsequence-after-one-replacement
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Earliest ending position for each prefix
        int j = 0;
        left[0] = -1;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            left[i + 1] = j;
            if (j < m) {
                j++;
            }
        }

        // Latest starting position for each suffix
        j = m - 1;
        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            right[i] = j;
            if (j >= 0) {
                j--;
            }
        }

        // No replacement needed
        if (left[n] < m) {
            return true;
        }

        // Try replacing one character
        for (int i = 0; i < n; i++) {
            if (left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}