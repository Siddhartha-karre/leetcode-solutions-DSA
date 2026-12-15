class Solution {
    private int m, n;

    private void dfs(int[] bounds, int r, int c, int[][] land, boolean[][] visited){
        if(r<0 || r>=m || c<0 || c>=n || visited[r][c] || land[r][c]==0) return;

        visited[r][c] = true;

        bounds[2] = (bounds[2]>r)? bounds[2]: r;
        bounds[3] = (bounds[3]>c)? bounds[3]: c;

        dfs(bounds, r+1, c, land, visited);
        dfs(bounds, r-1, c, land, visited);
        dfs(bounds, r, c+1, land, visited);
        dfs(bounds, r, c-1, land, visited);
    }

    public int[][] findFarmland(int[][] land) {
        this.m = land.length;
        this.n= land[0].length;
        boolean[][] visited = new boolean[m][n];
        List<int[]> res = new ArrayList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(land[i][j] == 1 && !visited[i][j]){
                    int[] bounds = new int[]{i, j, i, j};
                    dfs(bounds, i, j, land, visited);
                    res.add(bounds);
                }
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}