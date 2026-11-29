class Solution {
    public int findMirrorException(int[] nums) {
        for(int i=0; i<nums.length; i++){
            int num=nums[i];
            int rev=0;
            while(num!=0){
                int ld=num%10;
                rev=rev*10+ld;
                num=num/10;
            }
            boolean found = false;
            for(int j=0; j<nums.length; j++){
                if(nums[j]==rev){
                    found = true;
                    break;
                }
            }

            if(found !=true){
                return nums[i];
            }
        }
        return -1;
        
    }
}