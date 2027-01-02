// 1796. Second Largest Digit in a String
// https://leetcode.com/problems/second-largest-digit-in-a-string
// optim
class Solution {
    public int secondHighest(String s) {
        int max = -1, second = -1;
		for(int i=0;i<s.length();i++){
			char c = s.charAt(i);
			if(!Character.isDigit(c))
				continue;
			int n = c - '0';
			if(n > max){
				second = max;
				max = n;
			}else if(n < max && n > second){
				second = n;
			}
		}
        if(max == -1 || second == -1)
            return -1;
		return second;
    }
}

class Solution {
    public int secondHighest(String s) {
		var minHeap = new PriorityQueue<Integer>();
		var seen = new HashSet<Integer>();

        for(int i=0;i<s.length();i++){
			char c = s.charAt(i);
			if(Character.isDigit(c)){
				int n = Integer.parseInt(c+"");
				if(seen.contains(n))
					continue;
				seen.add(n);
				minHeap.add(n);
				if(minHeap.size()>=3){
					minHeap.poll();
				}
			}
		}
		if(minHeap.isEmpty() || minHeap.size() == 1)
			return -1;
		
		return minHeap.poll();
    }
}

class Solution {
    public int secondHighest(String s) {
		var set = new TreeSet<Integer>();
        for(int i=0;i<s.length();i++){
			char c = s.charAt(i);
			if(Character.isDigit(c)){
				int n = Integer.parseInt(c+"");
				set.add(n);
				if(set.size()>=3){
					set.pollFirst();
				}
			}
		}
		if(set.isEmpty() || set.size() == 1)
			return -1;
		return set.pollFirst();
    }
}