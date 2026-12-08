class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;
        long[] p = new long[n];
        p[0] = nums[0];
        for (int i = 1; i < n; i++) {
            p[i] = nums[i] + p[i - 1];
        }
        int v = 0;
        for (int i = 0; i <n -1; i++) {
            long a = p[i];
            long b =  (p[n - 1] - p[i]);
            if (a >= b) {
                v++;
            }
        }
        return v;
    }
}