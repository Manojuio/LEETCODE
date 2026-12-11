class Solution {
    public int searchInsert(int[] nums, int target) {
        int l = 0;
        int  h= nums.length - 1;
        int ans = nums.length;
        while (l <= h) {
            int m = (l + h) / 2;
            if (nums[m] == target) {
                return m;

            } else if (nums[m] < target) {
                l = m + 1;

            } else {
                h = m - 1;
                ans = m;

            }
        }
        return ans;
    }
}