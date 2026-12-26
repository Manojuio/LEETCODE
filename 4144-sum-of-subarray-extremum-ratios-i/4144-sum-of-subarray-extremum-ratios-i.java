class Solution {
    public double extremumRatioSum(int[] nums) {
        double totalSum = 0.0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int mn = nums[i];
            int mx = nums[i];

            for (int j = i; j < n; j++) {
                mn = Math.min(mn, nums[j]);
                mx = Math.max(mx, nums[j]);
                totalSum += (double) mx / mn;
            }
        }

        return totalSum;
    }
}