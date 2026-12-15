class Solution {
    int m;
    int n;
    int[][] land;

    int mr;
    int mc;

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        
        List<int[]>ans = new ArrayList<>();
        this.land = land;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(land[i][j]==1){
                 mr = i;
              mc = j;
                dfs(i, j);
                ans.add(new int[] { i, j, mr, mc });
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    public void dfs(int i, int j) {
        if (i >= m || j >= n || land[i][j] == 0) {
            return;
        }
        land[i][j] = 0;
     
        mr = Math.max(mr, i);
        mc = Math.max(mc, j);
        dfs(i + 1, j);
        dfs(i, j + 1);

    }
}