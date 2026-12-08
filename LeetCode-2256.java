// 2256. Minimum Average Difference
// https://leetcode.com/problems/minimum-average-difference
// optim
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
		
		long totalSum = 0;
		for(int x : nums){
			totalSum += x;
        }
        
        long prefixSum = 0;
		int ind = -1;
		long min = Long.MAX_VALUE;
		for(int i=0;i<n;i++){
			prefixSum += nums[i];
			long avg1 = prefixSum/(i+1);
			long avg2 = ((long)totalSum-prefixSum) / Math.max(1,(n-(i+1)));
			long diff = Math.abs(avg1 - avg2);
			if(diff < min){
				min = diff;
				ind = i;
			}
		}
		return ind;
    }
}
// naive
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
		long[] prefixSum = new long[n];
		long[] suffSum = new long[n];
		prefixSum[0] = nums[0];
		suffSum[n-1] = nums[n-1];
		for(int i=1;i<n;i++){
			prefixSum[i] = prefixSum[i-1] + nums[i];
		}
		for(int i=n-2;i>=0;i--){
			suffSum[i] = suffSum[i+1] + nums[i];
		}
		int ind = -1;
		long min = Long.MAX_VALUE;
		for(int i=0;i<n;i++){
			long avg1 = prefixSum[i]/(i+1);
			long sum2 = suffSum[i]-nums[i];
			long avg2 = 0;
			if(i!=n-1)
				avg2 = sum2 / (n-(i+1));
			else
				avg2 = sum2;
			long diff = Math.abs(avg1 - avg2);
			if(diff < min){
				min = diff;
				ind = i;
			}
		}
		return ind;
    }
}