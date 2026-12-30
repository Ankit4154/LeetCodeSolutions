// 2053. Kth Distinct String in an Array
// https://leetcode.com/problems/kth-distinct-string-in-an-array
class Solution {
    public String kthDistinct(String[] arr, int k) {
        var map = new LinkedHashMap<String, Integer>();
        for(String s : arr){
            map.put(s, map.getOrDefault(s, 0)+1);
        }
        int count = 0;
        for(var entry : map.entrySet()){
            if(entry.getValue() == 1){
                count++;
                if(count == k)
                    return entry.getKey();
            }
        }
        return "";
    }
}