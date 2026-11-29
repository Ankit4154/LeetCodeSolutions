// 2076. Process Restricted Friend Requests
// https://leetcode.com/problems/process-restricted-friend-requests
// optim
class Solution {
    int[] parent;
    int[] size;
	public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        
		parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++){
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] ans = new boolean[requests.length];

        for(int i=0;i<requests.length;i++){

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if(pu == pv){
                ans[i] = true;
                continue;
            }

            boolean possible = true;

            // Check all restrictions
            for(int[] r : restrictions){

                int a = find(r[0]);
                int b = find(r[1]);

                // Would merging pu and pv connect restricted people?
                if((a == pu && b == pv) || (a == pv && b == pu)){
                    possible = false;
                    break;
                }
            }

            if(possible){
                union(pu, pv);
                ans[i] = true;
            }
            else{
                ans[i] = false;
            }
        }

        return ans;
    }

    int find(int x){

        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int a, int b){

        if(size[a] < size[b]){
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;
        size[a] += size[b];
    }
}

// naive, TLE
class Solution {
    Set<String> rest;
	Set<Integer> visited;
	Boolean[][] dp;
	public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        
		int len = restrictions.length;
		rest = new HashSet<>();
		visited = new HashSet<>();
		dp = new Boolean[n+1][n+1];
		for(int i=0;i<len;i++){
			rest.add(restrictions[i][0]+","+restrictions[i][1]);
			rest.add(restrictions[i][1]+","+restrictions[i][0]);
		}
		List<List<Integer>> graph = new ArrayList<>();
		for(int i=0;i<n;i++){
			graph.add(new ArrayList<Integer>());
		}
		int rLen = requests.length;
		boolean[] out = new boolean[rLen];
		for(int i=0;i<rLen;i++){
			int u = requests[i][0];
			int v = requests[i][1];
			// if restricted nodes
			if(rest.contains(u+","+v)){
				dp[u][v] = false;
				dp[v][u] = false;
				out[i] = false;
				continue;
			}
			if(dp[u][v] != null){
				out[i] = dp[u][v];
				continue;
			}
			if(dp[v][u] != null){
				out[i] = dp[v][u];
				continue;
			}
			// add and check for possibility
			graph.get(u).add(v);
			graph.get(v).add(u);
			visited.add(u);
			visited.add(v);
			if(!isPossible(u, v, graph)){
				graph.get(u).remove(Integer.valueOf(v));
				graph.get(v).remove(Integer.valueOf(u));
				dp[u][v] = false;
				dp[v][u] = false;
				out[i] = false;
				continue;
			}
			dp[u][v] = true;
			dp[v][u] = true;
			out[i] = true;
		}
		
		return out;
    }
	
	boolean isPossible(int u, int v, List<List<Integer>> graph){
		Queue<Integer> bfs = new ArrayDeque<>();
		for(int v1 : visited){
			bfs.add(v1);
            Set<Integer> visited2 = new HashSet<>();
			while(!bfs.isEmpty()){
				int node = bfs.poll();
                visited2.add(node);
				for(int nei : graph.get(node)){
                    if(rest.contains(v1+","+nei))
						return false;
					if(visited2.contains(nei))
                        continue;
                    visited2.add(nei);
                    bfs.add(nei);
				}
			}
		}
		return true;
	}
}