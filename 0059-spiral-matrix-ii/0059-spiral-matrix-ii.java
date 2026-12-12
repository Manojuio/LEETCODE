class Solution {
    public int[][] generateMatrix(int n) {
        int[][] ans = new int[n][n];
        int t = 0;
        int b = n - 1;
        int l = 0;
        int r = n - 1;
        int w = 1;

        while (t <= b && l <= r) {
            // 1. Traverse left to right along the top row
            for (int i = l; i <= r; i++) {
                ans[t][i] = w++;
            }
            t++; // Move top boundary down

            // 2. Traverse top to bottom along the right column
            for (int j = t; j <= b; j++) {
                ans[j][r] = w++;
            }
            r--; // Move right boundary left

            // 3. Traverse right to left along the bottom row
            if (t <= b) {
                for (int i = r; i >= l; i--) {
                    ans[b][i] = w++;
                }
                b--; // Move bottom boundary up
            }

            // 4. Traverse bottom to top along the left column
            if (l <= r) {
                for (int j = b; j >= t; j--) {
                    ans[j][l] = w++;
                }
                l++; // Move left boundary right
            }
        }

        return ans;
    }
}