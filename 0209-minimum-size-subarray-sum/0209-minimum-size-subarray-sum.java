class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l  =0;
        int cs =0;
        int ans = Integer.MAX_VALUE;
        int n = nums.length;
        for(int r = 0;r<n;r++){
            cs +=nums[r];
            while(cs>=target && l<n){
                 ans = Math.min(ans,r-l+1);
                cs-=nums[l];
                l++;
            }
           
        }
        return ans==Integer.MAX_VALUE?0:ans;
    }
}