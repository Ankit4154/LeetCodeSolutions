// 2097. Valid Arrangement of Pairs
// https://leetcode.com/problems/valid-arrangement-of-pairs
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
		// populate graph & degrees
		Map<Integer, Integer> inDegree = new HashMap<>();
		Map<Integer, Integer> outDegree = new HashMap<>();
		for(int i=0;i<pairs.length;i++){
			if(graph.containsKey(pairs[i][0])){
				graph.get(pairs[i][0]).add(pairs[i][1]);
			}else{
				List<Integer> end = new ArrayList<>();
				end.add(pairs[i][1]);
				graph.put(pairs[i][0], end);
			}
			inDegree.put(pairs[i][1], inDegree.getOrDefault(pairs[i][1], 0)+1);
			outDegree.put(pairs[i][0], outDegree.getOrDefault(pairs[i][0], 0)+1);
		}
		int start = pairs[0][0];
        for(int node : outDegree.keySet()){
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if(out - in == 1){
                start = node;
                break;
            }
        }
		outDegree.clear();
		inDegree.clear();
		Deque<Integer> stack = new ArrayDeque<>();
		// traverse graph
		dfs(start, graph, stack);
		// construct answer
		int[][] out = new int[pairs.length][2];
		int ind = 0;
		int prev = stack.pop();
		while(!stack.isEmpty()){
			int curr = stack.pop();
			out[ind][0] = prev;
			out[ind][1] = curr;
			prev = curr;
			ind++;
		}
		return out;
    }
	void dfs(int node, Map<Integer, List<Integer>> graph, Deque<Integer> stack){
        List<Integer> edges = graph.get(node);
		while(edges != null && !edges.isEmpty()){
			int next = edges.remove(edges.size()-1);
			dfs(next, graph, stack);
		}
		stack.push(node);
	}
}