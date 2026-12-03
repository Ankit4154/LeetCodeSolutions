// 1203. Sort Items by Groups Respecting Dependencies
// https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item
        for(int i=0;i<n;i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }

        int totalGroups = m;

        List<List<Integer>> groupVsItems = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for(int i=0;i<totalGroups;i++){
            groupVsItems.add(new ArrayList<>());
            groupGraph.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            itemGraph.add(new ArrayList<>());
            groupVsItems.get(group[i]).add(i);
        }

        int[] groupIndegree = new int[totalGroups];
        int[] itemIndegree = new int[n];

        // Build both graphs
        for(int i=0;i<n;i++){
            for(int prev : beforeItems.get(i)){

                itemGraph.get(prev).add(i);

                if(group[prev] != group[i]){
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }else{
                    itemIndegree[i]++;
                }
            }
        }

        // Step 1: Topologically sort groups
        Queue<Integer> q = new ArrayDeque<>();

        for(int i=0;i<totalGroups;i++){
            if(groupIndegree[i] == 0){
                q.add(i);
            }
        }

        List<Integer> groupOrder = new ArrayList<>();

        while(!q.isEmpty()){
            int node = q.poll();
            groupOrder.add(node);

            for(int nei : groupGraph.get(node)){
                groupIndegree[nei]--;

                if(groupIndegree[nei] == 0){
                    q.add(nei);
                }
            }
        }

        if(groupOrder.size() != totalGroups){
            return new int[]{};
        }

        // Step 2: Topologically sort items within each group
        int[] result = new int[n];
        int idx = 0;

        for(int g : groupOrder){

            Queue<Integer> itemQ = new ArrayDeque<>();

            for(int item : groupVsItems.get(g)){
                if(itemIndegree[item] == 0){
                    itemQ.add(item);
                }
            }

            int count = 0;

            while(!itemQ.isEmpty()){
                int node = itemQ.poll();

                result[idx++] = node;
                count++;

                for(int nei : itemGraph.get(node)){

                    // Ignore dependencies belonging to other groups
                    if(group[node] != group[nei]){
                        continue;
                    }

                    itemIndegree[nei]--;

                    if(itemIndegree[nei] == 0){
                        itemQ.add(nei);
                    }
                }
            }

            // Cycle within this group
            if(count != groupVsItems.get(g).size()){
                return new int[]{};
            }
        }

        return result;
    }
}