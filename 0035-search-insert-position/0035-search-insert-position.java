class Solution {
    public int searchInsert(int[] nums, int target) {
        int ans = 0;
        int l = 0;
        int r = nums.length-1;

        while(l<=r){
            int m = (l+r)/2;
            if(nums[m]==target){
                return m;
            }
            else if(nums[m]<target){
                l = m+1;
                ans = l;
            }
            else{
                r=m-1;
                ans = m;
            }
        }
        return ans;
    }
}