class Solution {
    public int countSubarrays(int[] nums) {
        HashSet< Integer> s = new HashSet<>();
        int n = nums.length;
        for(int i:nums){
            s.add(i);
        }
        return n - s.size();
    }
}