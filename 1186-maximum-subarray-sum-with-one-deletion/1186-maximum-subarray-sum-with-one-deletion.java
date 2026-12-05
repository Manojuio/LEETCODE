class Solution {

    int n;
    int[] arr;

    public int maximumSum(int[] arr) {
        n = arr.length;
        this.arr = arr;
        Integer[][][] dp = new Integer[n][2][2];
        return f(0, 0, 0, dp);
    }

    public int f(int i, int s, int d, Integer[][][] dp) {
        if (i == n && s == 1) {
            return 0;
        }
        if (i == n && s == 0) {
            return -1000000000;
        }
        if (dp[i][s][d] != null)
            return dp[i][s][d];
        int p, np = -1000000000;
        p = arr[i] + f(i + 1, 1, d, dp);
        if (s == 1 && d == 0) {

            np = f(i + 1, 1, 1, dp);
        }
        if (s == 0) {

            np = f(i + 1, 0, 0, dp);
        }
        if (s == 1) {
            return dp[i][s][d] = Math.max(0, Math.max(p, np));
        }
        return dp[i][s][d] = Math.max(p, np);
    }
}