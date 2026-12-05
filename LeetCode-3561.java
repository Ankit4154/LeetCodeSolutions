// 3561. Resulting String After Adjacent Removals
// https://leetcode.com/problems/resulting-string-after-adjacent-removals
// optim
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(sb.length() > 0) {
                char prev = sb.charAt(sb.length()-1);

                int diff = Math.abs(ch - prev);

                if(diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }

            sb.append(ch);
        }
		return sb.toString();
    }
}
// naive
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int i = 1;

        while(i < sb.length()) {
            char f = sb.charAt(i-1);
            char sec = sb.charAt(i);

            int diff = Math.abs(f-sec);

            if(diff == 1 || diff == 25) {
                sb.delete(i-1, i+1);

                // Recheck the previous adjacent pair
                i = Math.max(1, i-1);
            } else {
                i++;
            }
        }
		return sb.toString();
    }
}