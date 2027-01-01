// 278. First Bad Version
// https://leetcode.com/problems/first-bad-version
// optim
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
		int low = 1, high = n;
		int ans = 0;
		while(low <= high){
			int mid = low + (high-low)/2;
			if(isBadVersion(mid)){
				ans = mid;
				high = mid - 1;
			}else{
				low = mid + 1;
			}
		}
		return ans;
    }
}
// naive, TLE
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        for(int i=1;i<=n;i++){
            if(isBadVersion(i))
                return i;
        }
        return 0;
    }
}