class Solution {
    public boolean validMountainArray(int[] nums) {
        int n = nums.length;
        int i = 1;
        
        while(i<n && nums[i-1]<nums[i]){
         
            i++;
        }
        if(i==1 || i ==n){
            return false;
        }
        while(i< n && nums[i-1]>nums[i] ){
         
            i++;

        }
        return i==n;
    }
}