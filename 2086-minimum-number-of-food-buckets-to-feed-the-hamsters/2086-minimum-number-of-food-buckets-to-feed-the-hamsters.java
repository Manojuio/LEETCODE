class Solution {

    public int minimumBuckets(String s) {
        int n = s.length();
        int[] dp = new int[n];
        Arrays.fill(dp,Integer.MIN_VALUE);
        if(n==1 && s.charAt(0)=='H') return -1;
         if(n==1 && s.charAt(0)=='.') return 0;
        if (n >= 2) {
            if (s.charAt(0) == 'H' && s.charAt(1) == 'H') {
                return -1;
            }
            if (s.charAt(n - 1) == 'H' && s.charAt(n - 2) == 'H') {
                return -1;
            }
        }
        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i) == 'H') {
                if (s.charAt(i - 1) == 'H' && s.charAt(i + 1) == 'H') {
                    return -1;
                }
            }
        }
        return f(0, s,dp);
    }

    public int f(int i, String s,int[]dp) {
        int n = s.length();
        if (i >= n) {
            return 0;
        }
        if(dp[i]!=Integer.MIN_VALUE) return dp[i];
        if (s.charAt(i) == 'H') {
            if (i + 1 < n && s.charAt(i + 1) == '.') {
                return dp[i]=1 + f(i + 3, s,dp);
            } else if (i > 0 && s.charAt(i - 1) == '.') {
                return dp[i]=1 + f(i + 1, s,dp);
            }
        }
        return dp[i]= f(i + 1, s,dp);

    }
}