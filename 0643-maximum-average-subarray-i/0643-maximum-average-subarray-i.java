class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double ans = 0;
        int n = nums.length;
        double avg =0;

        for(int i =0;i<k;i++){
            ans +=nums[i];
        }
        avg = ans/k;
        for(int i = 0;i<n-k;i++){
                ans = ans-nums[i]+nums[i+k];
                avg = Math.max(avg,ans/k);
        }
        return avg;
    }
}