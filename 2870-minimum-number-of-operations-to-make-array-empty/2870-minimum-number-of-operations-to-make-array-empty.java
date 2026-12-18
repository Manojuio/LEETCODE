class Solution {
    public int minOperations(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {

            if (hm.containsKey(nums[i])) {
                hm.put(nums[i], hm.get(nums[i]) + 1);
            } else {
                hm.put(nums[i], 1);
            }
        }
        int op = 0;
        for(int k:hm.keySet()){
            if(hm.get(k)==1){
                return -1;
            }
          op +=(hm.get(k)+2)/3;
        }
        return op;
    }
}