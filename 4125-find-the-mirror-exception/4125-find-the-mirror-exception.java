import java.math.BigDecimal;
class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        for(int i = 0;i<n;i++){
            if(f(nums[i],nums)){
                return nums[i];
            }
        }
        return -1;
    }
    public boolean f(int i,int[]nums){
        int rev = 0;
        while(i!=0){
            int r = i%10;
            rev = rev*10+r;
            i=i/10;
        }
        int res= BigDecimal.valueOf(rev).stripTrailingZeros().intValue(); 
        for(int j = 0;j<nums.length;j++){
            if(res==nums[j]){
                return false;
            }
        }
        return true;

    }
}