// 2262. Total Appeal of A String
// https://leetcode.com/problems/total-appeal-of-a-string
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long sum = 0;

        for(int i = 0; i < n; i++) {
            char c = s.charAt(i);
            int prev = last[c - 'a'];

            sum += (long)(i - prev) * (n - i);

            last[c - 'a'] = i;
        }

        return sum;
    }
}