class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] p = new long[n];
        p[0] = nums[0];
        for (int i = 1; i < n; i++) {
            p[i] = nums[i] + p[i - 1];
        }
        long ans = Integer.MAX_VALUE;
        int ii = 0;
        for (int i = 0; i < n; i++) {

            long a = p[i] / (i + 1);
            long b = (i == n - 1) ? 0 : (p[n - 1] - p[i]) / (n - i - 1);
            long diff = Math.abs(a - b);
            if (diff < ans) {
                ans = diff;
                ii = i;
            }

        }
        return ii;
    }
}