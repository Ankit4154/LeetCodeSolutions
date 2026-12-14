// 2088. Count Fertile Pyramids in a Land
// https://leetcode.com/problems/count-fertile-pyramids-in-a-land
class Solution {
    int m, n;
    int[][] down, up;

    public int countPyramids(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        down = new int[m][n];
        up = new int[m][n];

        for(int i = 0; i < m; i++) {
            Arrays.fill(down[i], -1);
            Arrays.fill(up[i], -1);
        }

        int count = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1) {
                    count += Math.max(0, solve(i, j, grid) - 1);
                    count += Math.max(0, solveReverse(i, j, grid) - 1);
                }
            }
        }

        return count;
    }

    // Normal pyramid: expand downwards
    int solve(int r, int c, int[][] grid) {
        if(r >= m || c < 0 || c >= n || grid[r][c] == 0)
            return 0;

        if(down[r][c] != -1)
            return down[r][c];

        int height = 1;

        if(r + 1 < m && c - 1 >= 0 && c + 1 < n &&
           grid[r + 1][c] == 1) {

            height += Math.min(
                solve(r + 1, c - 1, grid),
                solve(r + 1, c + 1, grid)
            );
        }

        return down[r][c] = height;
    }

    // Inverse pyramid: expand upwards
    int solveReverse(int r, int c, int[][] grid) {
        if(r < 0 || c < 0 || c >= n || grid[r][c] == 0)
            return 0;

        if(up[r][c] != -1)
            return up[r][c];

        int height = 1;

        if(r - 1 >= 0 && c - 1 >= 0 && c + 1 < n &&
           grid[r - 1][c] == 1) {

            height += Math.min(
                solveReverse(r - 1, c - 1, grid),
                solveReverse(r - 1, c + 1, grid)
            );
        }

        return up[r][c] = height;
    }
}