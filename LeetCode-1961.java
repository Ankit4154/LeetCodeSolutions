// 1961. Check If String Is a Prefix of Array
// https://leetcode.com/problems/check-if-string-is-a-prefix-of-array
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
		StringBuilder sb = new StringBuilder();
		for(String word : words){
			sb.append(word);
			if(sb.length() > n){
				return false;
			}
			if(sb.length() == n && s.equals(sb.toString())){
				return true;
			}
		}
		return false;
    }
}