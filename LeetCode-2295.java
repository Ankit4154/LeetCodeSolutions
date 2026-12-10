// 2295. Replace Elements in an Array
// https://leetcode.com/problems/replace-elements-in-an-array/
// optim, saved some space by removing hashmap objects
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
		int n = nums.length;
		var map = new HashMap<Integer, Integer>();
		for(int i=0;i<n;i++){
			map.put(nums[i], i);
		}
		 for(int[] op : operations){
            int idx = map.get(op[0]);

            nums[idx] = op[1];

            map.remove(op[0]);
            map.put(op[1], idx);
        }
		return nums;
    }
}
// naive
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
		int n = nums.length;
		var map = new HashMap<Integer, Integer>();
		for(int i=0;i<n;i++){
			map.put(nums[i], i);
		}
		for(int i=0;i<operations.length;i++){
			nums[map.get(operations[i][0])] = operations[i][1];
            map.put(operations[i][1], map.get(operations[i][0]));
		}
		return nums;
    }
}