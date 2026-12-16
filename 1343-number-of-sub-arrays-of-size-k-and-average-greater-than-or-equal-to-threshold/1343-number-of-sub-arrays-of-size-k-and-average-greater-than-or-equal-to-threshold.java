class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
        int ans = 0;
        int n = nums.length;
        int avg =0;
        int cnt =0;
        for(int i =0;i<k;i++){
            ans +=nums[i];
        }
       
        avg = ans/k;
        if(avg>=threshold){
            cnt++;
        }
        for(int i = 0;i<n-k;i++){
                ans = ans-nums[i]+nums[i+k];
                avg =ans/k;
                if(avg>=threshold){
                    cnt++;
                }
        }
        return cnt;

    }
}