// 3964. Minimum Lights to Illuminate a Road
// https://leetcode.com/problems/minimum-lights-to-illuminate-a-road
// optim
class Solution {
    public int minLights(int[] lights) {
		int n = lights.length;
        int[] diff = new int[n+1];

        // Step 1: Record coverage ranges of existing bulbs
        for(int i=0;i<n;i++){
            if(lights[i] == 0)
                continue;

            int v = lights[i];
            int start = Math.max(0, i-v);
            int end = Math.min(n-1, i+v);

            diff[start]++;
            diff[end+1]--;
        }

        // Step 2: Find uncovered positions and install bulbs
        int count = 0;
        int active = 0;

        for(int i=0;i<n;i++){
            active += diff[i];

            if(active == 0){
                count++;

                int pos = Math.min(n-1, i+1);
                int end = Math.min(n-1, pos+1);

                active++;
                diff[end+1]--;
            }
        }

        return count;
    }
}

// naive , TLE
class Solution {
    public int minLights(int[] lights) {
		int n = lights.length;
        boolean[] visible = new boolean[n];
		for(int i=0;i<n;i++){
			if(lights[i] == 0)
				continue;
			int v = lights[i];
			int start = Math.max(0, i-v);
			int end = Math.min(n-1, i+v);
			for(int x=start;x<=end;x++){
				visible[x] = true;
			}
		}
		int count = 0;
		for(int i=0;i<n;i++){
			if(!visible[i]){
                count++;

                int pos = Math.min(n-1, i+1);

                i = Math.min(n-1, pos+1);
            }
		}
        return count;
		
    }
}