class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        if (m <= 1 || n <= 1)
            return 0;
        int[][] memo = new int[m][n];
        int ans = 0;

        for (int r = m - 1; r >= 0; --r) {
            for (int c = 0; c < n; ++c) {
                if (grid[r][c] == 0)
                    memo[r][c] = -1;
                else if (r == m - 1 || c == 0 || c == n - 1)
                    memo[r][c] = 0;
                else {
                    memo[r][c] = Math.min(
                            Math.min(memo[r + 1][c], memo[r + 1][c - 1]),
                            memo[r + 1][c + 1]) + 1;
                    ans+=memo[r][c];
                }
            }
        }

        for (int r = 0; r < m; ++r) {
            for (int c = 0; c < n; ++c) {
                if (grid[r][c] == 0)
                    memo[r][c] = -1;
                else if (r == 0 || c == 0 || c == n - 1)
                    memo[r][c] = 0;
                else{
                    memo[r][c] = Math.min(
                            Math.min(memo[r - 1][c], memo[r - 1][c - 1]),
                            memo[r - 1][c + 1]) + 1;
                    ans+= memo[r][c];
                }
            }
        }

        return ans;
    }
}