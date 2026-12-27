class Solution {
    public int splitArray(int[] nums, int k) {
        int l  = nums[0];
        int h  = nums[0];
        for(int i = 1;i<nums.length;i++){
            l = Math.max(l,nums[i]);
            h+= nums[i];
        }
        while(l<=h){
            int m = (l+h)/2;
             if(f(nums,m)>k){
                l = m+1;
            }
            else{
               h = m-1;
            }
        }
        return l;
    }
    public int f(int[]n,int p){
        int s = 1;
        int ps = 0;
        for(int i =0;i<n.length;i++){
            if(ps+n[i]<=p){
                ps+=n[i];
            }
            else{
                s++;
                ps = n[i];
            }
        }
        return s;
    }
}