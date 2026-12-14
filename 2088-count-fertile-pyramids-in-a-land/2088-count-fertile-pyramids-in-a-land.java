class Solution {
    private int m, n;
    private int countUpright(int r, int c, int[][] grid, int[][] memoUp){
        if(r<0 || r>m-1 || c<0 || c>n-1 || grid[r][c] == 0) return -1;
        if(r == m-1 || c==0 || c== n-1) return memoUp[r][c] = 0;
        if(memoUp[r][c]!= -2) return memoUp[r][c];
        return memoUp[r][c] = Math.min(
            Math.min(countUpright(r+1, c, grid, memoUp), countUpright(r+1, c-1, grid, memoUp)),
            countUpright(r+1, c+1, grid, memoUp)) + 1;
    }
    private int countInverse(int r, int c, int[][] grid, int[][] memoDown){
        if(r<0 || r>m-1 || c<0 || c>n-1 || grid[r][c] == 0) return -1;
        if(r == 0 || c==0 || c== n-1) return memoDown[r][c] = 0;
        if(memoDown[r][c]!=-2) return memoDown[r][c];
        return memoDown[r][c] = Math.min(
            Math.min(countInverse(r-1, c, grid, memoDown), countInverse(r-1, c-1, grid, memoDown)),
            countInverse(r-1, c+1, grid, memoDown)) + 1;
    }
    public int countPyramids(int[][] grid) {
        this.m = grid.length;
        this.n = grid[0].length;
        int[][] memoUp = new int[m][n], memoDown = new int[m][n];
        if(m<=1 || n<=1) return 0;
        for(int[] arr: memoUp) Arrays.fill(arr, -2);
        for(int[] arr: memoDown) Arrays.fill(arr, -2);
        int ans = 0;
        for(int i = 0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1) 
                ans += countUpright(i, j, grid, memoUp) + countInverse(i, j, grid, memoDown);
            }
        }

        return ans;
    }
}