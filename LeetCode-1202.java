// 1202. Smallest String With Swaps
// https://leetcode.com/problems/smallest-string-with-swaps/
// optim : O(V+E)
class Solution {
	int[] visited;
	Map<Integer, List<Character>> groupVsChars = new HashMap<>();
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
		int n = s.length();
		visited = new int[n];
		List<List<Integer>> graph = new ArrayList<>();
		for(int i=0;i<n;i++){
			graph.add(new ArrayList<Integer>());
		}
		for(int i=0;i<pairs.size();i++){
			int u = pairs.get(i).get(0);
			int v = pairs.get(i).get(1);
			graph.get(u).add(v);
			graph.get(v).add(u);
		}
		// ind vs group
		int group = 0;
		StringBuilder out = new StringBuilder();
		for(int i=0;i<n;i++){
			List<Character> chars = new ArrayList<>();
			if(visited[i] == 0){
				group++;
				bfs(i, graph, s, group);
				chars = groupVsChars.get(group);
			}else{
				chars = groupVsChars.get(visited[i]);
			}
			char c = '\0';
			if(!chars.isEmpty()){
				c = chars.get(chars.size()-1);
				chars.remove(chars.size()-1);
			}
			out.append(c);
		}
		return out.toString();
    }
	
	void bfs(int ind, List<List<Integer>> graph, String s, int group){
		Queue<Integer> q = new ArrayDeque<>();
		int[] alpha = new int[26];
		q.add(ind);
		visited[ind] = group;
		alpha[s.charAt(ind) - 'a']++;
		while(!q.isEmpty()){
			int node = q.poll();
			for(int nei : graph.get(node)){
				if(visited[nei] == 0){
					alpha[s.charAt(nei) - 'a']++;
					visited[nei] = group;
					q.add(nei);
				}
			}
		}
		List<Character> chars = sortAlpha(alpha);
		groupVsChars.put(group, chars);
		return;
	}
	
	List<Character> sortAlpha(int[] alpha){
		List<Character> chars = new ArrayList<>();
		for(int i=alpha.length-1;i>=0;i--){
			if(alpha[i]>0){
                for(int k=1;k<=alpha[i];k++)
                    chars.add((char)(i + 'a'));
            }
				
		}
		return chars;
	}
}
// naive
// Time complexity:
// for graph exploration and calculating connected components, 
// V(Vertices) == s.length , E(Edges) == pairs.size()
// Building graph = O(V+E)
// BFS = O(V+E)
// Then we sorted the stored nodes/vertices
// Sorting = O(VlogV)
// Constructing Output = O(V)
// Overall Time : O(V+E) + O(V+E) + O(VlogV) + O(V) == O(V + E + VlogV) == O(VlogV + E)
// Worst case as per given constraints : V = 10^5 & E = 10^5, 
// O(V+E) == 10^5 + 10^5 == 2*10^5
// O(VlogV) == 10^5*log10^5 == 10^5 * 5log2(10) == 10^5 * 5 * 3.32 == 10^5 * 16.609 == 1.66 * 10^6
// Space complexity : 
// Let G == No. of connected components
// Graph = O(V+2E) == O(V+E) 
// Visited map = O(V)
// BFS Queue = O(V) worst case
// GroupVsChars map = O(G + V) == O(V)
// Temporary Chars list = O(V) worst case 
// Output StringBuilder = O(V)
// Overall Space : O(V+E) 
class Solution {
	Map<Integer, Integer> visited = new HashMap<>();
	Map<Integer, List<Character>> groupVsChars = new HashMap<>();
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
		int n = s.length();
		List<List<Integer>> graph = new ArrayList<>();
		for(int i=0;i<n;i++){
			graph.add(new ArrayList<Integer>());
		}
		for(int i=0;i<pairs.size();i++){
			int u = pairs.get(i).get(0);
			int v = pairs.get(i).get(1);
			graph.get(u).add(v);
			graph.get(v).add(u);
		}
		// ind vs group
		int group = 0;
		StringBuilder out = new StringBuilder();
		for(int i=0;i<n;i++){
			List<Character> chars = new ArrayList<>();
			if(!visited.containsKey(i)){
				group++;
				bfs(i, graph, s, group);
				chars = groupVsChars.get(group);
			}else{
				int cGroup = visited.get(i);
				chars = groupVsChars.get(cGroup);
			}
			char c = '\0';
			if(!chars.isEmpty()){
				c = chars.get(chars.size()-1);
				chars.remove(chars.size()-1);
			}
			out.append(c);
		}
		return out.toString();
    }
	
	void bfs(int ind, List<List<Integer>> graph, String s, int group){
		Queue<Integer> q = new ArrayDeque<>();
		List<Character> chars = new ArrayList<>();
		q.add(ind);
		visited.put(ind, group);
		chars.add(s.charAt(ind));
		while(!q.isEmpty()){
			int node = q.poll();
			for(int nei : graph.get(node)){
				if(!visited.containsKey(nei)){
					chars.add(s.charAt(nei));
					visited.put(nei, group);
					q.add(nei);
				}
			}
		}
		Collections.sort(chars, Collections.reverseOrder());       
		groupVsChars.put(group, chars);
		return;
	}
}