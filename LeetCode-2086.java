// 2086. Minimum Number of Food Buckets to Feed the Hamsters
// https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters
// optim
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
		char[] s = hamsters.toCharArray();
        int count = 0;

        for(int i = 0; i < n; i++) {
            if(s[i] != 'H')
                continue;

            // Already has a bucket on the left
            if(i > 0 && s[i-1] == 'B')
                continue;

            // Prefer placing bucket on the right
            if(i+1 < n && s[i+1] == '.') {
                s[i+1] = 'B';
                count++;
            }
            // Otherwise place bucket on the left
            else if(i > 0 && s[i-1] == '.') {
                s[i-1] = 'B';
                count++;
            }
            else {
                return -1;
            }
        }

        return count;
    }
}

// naive
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
		char[] s = hamsters.toCharArray();
		char start = s[0];
		char end = s[n-1];
		// length 1 edge case
		if(n == 1){
            if(start == 'H')
                return -1;
            return 0;
        }
        // length 2 edge case
        if(n == 2){
			if(start == 'H' && end == 'H')
				return -1; // not possible
			if(start == '.' && end == '.')
				return 0;
			return 1;
		}
		int count = 0;
		if((start == 'H' && s[1] == 'H') || (end == 'H' && s[n-2] == 'H'))
			return -1; // not possible
		if(start == 'H' && s[1] == '.'){
            count++;
            s[1] = 'O';
        }
		if(end == 'H' && s[n-2] == '.'){
			count++;
            s[n-2] = 'O';
        }
		for(int i=1;i<n-1;i++){
			if(s[i] != 'H')
				continue;
			if(s[i-1] == 'H' && s[i+1] == 'H')
				return -1; // not possible
			if(s[i-1] == '.' && s[i+1] == 'H'){
				s[i-1] = 'O';
				count++;
			}else if(s[i-1] == '.' && s[i+1] == '.'){
				s[i+1] = 'O';
				count++;
			}else if(s[i-1] == 'H' && s[i+1] == '.'){
				s[i+1] = 'O';
				count++;
			}
		}
		return count;
    }
}