// 1844. Replace All Digits with Characters
// https://leetcode.com/problems/replace-all-digits-with-characters
// optim
class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for(int i=1;i<arr.length;i+=2){
            arr[i] = (char)(arr[i-1] + (arr[i] - '0'));
        }

        return new String(arr);
    }
}

//naive
class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
            char c = s.charAt(i-1);
            int n = Integer.parseInt(s.charAt(i)+"");
            sb.setCharAt(i,(char)(c + n));
        }
        return sb.toString();
    }
}