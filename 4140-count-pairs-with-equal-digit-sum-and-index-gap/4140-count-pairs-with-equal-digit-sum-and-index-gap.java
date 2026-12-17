class Solution {
    public int s(int n){
        if(n<10) return n;
        int s = 0;
        while(n!=0){
            int r = n%10;
            s+=r;
            n = n/10;
        }
        return s;
    }
    public long countPairs(int[] nums, int d) {
        long ans = 0;
        int n = nums.length;
        long[] freq = new long[82];
        for(int j =d;j<n;j++){
            freq[s(nums[j-d])]++;
            ans+=freq[s(nums[j])];
        }
        return ans;

    }
}