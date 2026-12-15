// 1992. Find All Groups of Farmland
// https://leetcode.com/problems/find-all-groups-of-farmland
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        var result = new ArrayList<int[]>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(land[i][j] == 1 &&
                   (i == 0 || land[i-1][j] == 0) &&
                   (j == 0 || land[i][j-1] == 0)) {

                    int r = i;
                    int c = j;

                    // Find bottom-right corner
                    while(r < m && land[r][j] == 1) {
                        r++;
                    }

                    while(c < n && land[i][c] == 1) {
                        c++;
                    }

                    result.add(new int[]{i, j, r-1, c-1});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}