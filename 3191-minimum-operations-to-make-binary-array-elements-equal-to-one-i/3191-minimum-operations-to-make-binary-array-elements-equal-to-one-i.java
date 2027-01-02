class Solution {
    public int minOperations(int[] nums) {
        int nz = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            if(nums[i]==0){
                 nz++;
            for (int j = i; j < i + 3; j++) {
                
                if (nums[j] == 0) {
                   
                    nums[j] = 1;
                
               
            }
            else{
                nums[j]=0;
            }
            }
            }
        }
        boolean is = true;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                is  = false;
                break;

            }
        }
        if(!is){
            return -1;
        }
        return nz;
    }
}