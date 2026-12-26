class Solution {
    public int minimumSize(int[] nums, int op) {
        int l  =1;
        int r = nums[0];
        for(int i = 0;i<nums.length;i++){
            r = Math.max(r,nums[i]);
        }
        while(l<=r){
            int  m = (l+r)/2;
            if(f(nums,m)>op){
                l = m+1;
            }
            else{
                r = m-1;
            }
        }
        return l;
    }
    public long f(int[]nums,int m){
        long ts = 0;
        for(int i = 0;i<nums.length;i++){
            ts+=(nums[i]-1)/m;
        }
        return ts;
    }
}