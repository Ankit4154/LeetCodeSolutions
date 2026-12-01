// 1201. Ugly Number III
// https://leetcode.com/problems/ugly-number-iii/
class Solution {

	long gcd(long a, long b){
		while(b!=0){
			long temp = b;
			b = a % b;
			a = temp;
		}
		return a;
	}
	long lcm(long a, long b){
		return (a / gcd(a, b)) * b;
	}
    public int nthUglyNumber(int n, int a, int b, int c) {
		
		long ab = lcm(a, b);
		long bc = lcm(b, c);
		long ac = lcm(a, c);
		long abc = lcm(ab, c);
		
		long left = 1;
		long right = 2_000_000_000L;
		while(left < right){
			long mid = left + (right-left)/2;
			
			long count = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;
			if(count >= n){
				right = mid;
			}else{
				left = mid + 1;
			}
		}
		return (int)left;
    }
}