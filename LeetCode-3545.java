// 3545. Minimum Deletions for At Most K Distinct Characters
// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters
//optim
class Solution {
    public int minDeletion(String s, int k) {
		int[] freq = new int[26];

        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }

        List<Integer> list = new ArrayList<>();

        for(int f : freq){
            if(f > 0)
                list.add(f);
        }

        if(list.size() <= k)
            return 0;

        Collections.sort(list);

        int count = 0;
        int limit = list.size()-k;

        for(int i=0;i<limit;i++){
            count += list.get(i);
        }

        return count;
    }
}

// naive
class Solution {
    public int minDeletion(String s, int k) {
		int n = s.length();
		var map = new HashMap<Character, Integer>();
		for(int i=0;i<n;i++){
			char c = s.charAt(i);
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		if(map.size() <= k)
			return 0;
        List<Integer> list = new ArrayList<>(map.values());
		Collections.sort(list);
		int limit = map.size() - k;
		int count = 0;
		for(int i=0;i<limit;i++){
			count+=list.get(i);
		}
		return count;
		
		
    }
}