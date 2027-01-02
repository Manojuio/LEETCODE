class Solution {
    public int maxSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] pre = new int[m][n + 1];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                pre[i][j + 1] = pre[i][j] + grid[i][j];
            }
        }

        int max = 0;
        for (int i = 0; i <= m - 3; i++) {
            for (int j = 0; j <= n - 3; j++) {
                int top = pre[i][j + 3] - pre[i][j];
                int mid = grid[i + 1][j + 1];
                int bot = pre[i + 2][j + 3] - pre[i + 2][j];
                int sum = top + mid + bot;
                if (sum > max) {
                    max = sum;
                }
            }
        }

        return max;
    }
}