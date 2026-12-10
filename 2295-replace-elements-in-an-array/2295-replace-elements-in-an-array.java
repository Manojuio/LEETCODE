class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
       int[] pos = new int[1000001];
        for(int i = 0;i<n;i++){
            pos[nums[i]]=i;
        }
        for(int i=0;i<m;i++){
            int a = operations[i][0];
            int b = operations[i][1];
            int idx = pos[a];
            nums[idx]=b;
            pos[b]=idx;
        }
        return nums;
    }
}