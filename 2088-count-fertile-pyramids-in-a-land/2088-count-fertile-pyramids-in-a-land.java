class Solution {
    int[][] grid;
    int m;
    int n;

    public int countPyramids(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        int ans = 0;
        int[][] dp1 = new int[m][n];
        int[][] dp2 = new int[m][n];
        for (int i = 0; i < m; i++) {

            Arrays.fill(dp1[i], -1);
            Arrays.fill(dp2[i], -1);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != 0) {
                    int h1 = fn(i, j, dp1);
                    int h2 = fi(i, j, dp2);
                    if (h1 > 1)
                        ans += h1 - 1;
                    if (h2 > 1)
                        ans += h2 - 1;
                }
            }
        }
        return ans;
    }

    public int fn(int i, int j, int[][]dp1) {
        if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] == 0) {
            return 0;
        }
        if (dp1[i][j] != -1)
            return dp1[i][j];
        int dl = fn(i + 1, j - 1,dp1);
        int d = fn(i + 1, j,dp1);
        int dr = fn(i + 1, j + 1,dp1);
        return dp1[i][j] = 1 + Math.min(d, Math.min(dl, dr));
    }

    public int fi(int i, int j, int[][] dp1) {
        if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] == 0) {
            return 0;
        }
        if (dp1[i][j] != -1)
            return dp1[i][j];
        int dl = fi(i - 1, j - 1,dp1);
        int d = fi(i - 1, j,dp1);
        int dr = fi(i - 1, j + 1,dp1);
        return dp1[i][j]= 1 + Math.min(d, Math.min(dl, dr));
    }
}