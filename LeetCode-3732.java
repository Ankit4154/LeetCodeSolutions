// 3732. Maximum Product of Three Elements After One Replacement
// https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement
// optim , O(n)
class Solution {
    public long maxProduct(int[] nums) {
		int max1 = 0, max2 = 0;
		for(int n : nums){
			n = Math.abs(n);
			if(n >= max1){
				max2 = max1;
				max1 = n;
			}else if(n > max2){
				max2 = n;
			}
		}
		
		return (long)max1 * max2 * 1_00_000;
    }
}

// naive, O(nlogn)
class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
		int max = 1_00_000;
		var maxHeap = new PriorityQueue<Integer>((a,b) -> Integer.compare(b, a));		
		for(int i=0;i<n;i++){
			if(nums[i]!=0){
                maxHeap.add(Math.abs(nums[i]));
            }
		}
		if(maxHeap.size() == 1 || maxHeap.isEmpty())
			return 0; // 2-3 numbers are zero, so replacement not possible
		int f = maxHeap.poll();
		int s = maxHeap.poll();
		return (long)f * s * max;
    }
}