// 3842. Toggle Light Bulbs
// https://leetcode.com/problems/toggle-light-bulbs
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        int[] arr = new int[101];
        for(int i=0;i<n;i++){
            arr[bulbs.get(i)]++;
        }
        List<Integer> out = new ArrayList<>();
        for(int i=0;i<101;i++){
            if(arr[i]%2!=0) {
                out.add(i);
            }
        }
        return out;
    }
}
