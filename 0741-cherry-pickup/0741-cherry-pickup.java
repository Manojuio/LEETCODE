class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        Integer[][][] memo = new Integer[n][n][n];
        int ans = solve(0, 0, 0, 0, grid, memo);
        return Math.max(0, ans);
    }

    private int solve(int r1, int c1, int r2, int c2, int[][] grid, Integer[][][] memo) {
        int n = grid.length;

        // 1. Base Case: Out of bounds or hit a thorn (-1)
        if (r1 >= n || c1 >= n || r2 >= n || c2 >= n || 
            grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return Integer.MIN_VALUE;
        }

        // 2. Base Case: Both reached (n - 1, n - 1)
        if (r1 == n - 1 && c1 == n - 1 && r2 == n - 1 && c2 == n - 1) {
            return grid[r1][c1];
        }

        // Check memo table
        if (memo[r1][c1][r2] != null) {
            return memo[r1][c1][r2];
        }

        // 3. Collect cherries for current step
        int cherries = 0;
        if (r1 == r2 && c1 == c2) {
            cherries = grid[r1][c1];
        } else {
            cherries = grid[r1][c1] + grid[r2][c2];
        }

        // 4. Try all 4 combinations of moving Down or Right
        int f1 = solve(r1 + 1, c1, r2 + 1, c2, grid, memo);
        int f2 = solve(r1 + 1, c1, r2, c2 + 1, grid, memo);
        int f3 = solve(r1, c1 + 1, r2 + 1, c2, grid, memo);
        int f4 = solve(r1, c1 + 1, r2, c2 + 1, grid, memo);

        int bestNext = Math.max(Math.max(f1, f2), Math.max(f3, f4));

        if (bestNext == Integer.MIN_VALUE) {
            return memo[r1][c1][r2] = Integer.MIN_VALUE;
        }

        return memo[r1][c1][r2] = cherries + bestNext;
    }
}