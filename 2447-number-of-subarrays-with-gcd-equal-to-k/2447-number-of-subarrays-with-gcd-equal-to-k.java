class Solution {
    public int subarrayGCD(int[] nums, int k) {
        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            int currentGcd = 0;
            // Start j at i to include single-element subarrays
            for (int j = i; j < n; j++) {
                currentGcd = gcd(currentGcd, nums[j]);
                
                if (currentGcd == k) {
                    count++;
                } else if (currentGcd < k) {
                    // Optimization: GCD only decreases or stays the same as we expand
                    break;
                }
            }
        }
        
        return count;
    }

    // Euclidean algorithm to calculate GCD
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}