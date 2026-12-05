class Solution {

    public int maximumSum(int[] arr) {
        int n = arr.length;
        int[][][] dp = new int[n+1][2][2];
        dp[n][1][0] = 0;
        dp[n][1][1] = 0;
        dp[n][0][0] = -1000000000;
        dp[n][0][1] = -1000000000;
        for(int i = n-1;i>=0;i--){
            for(int s = 0;s<2;s++){
                for(int d =0 ;d<2;d++){
                    int  p =arr[i]+dp[i+1][1][d];
                    int np = -1000000000;
                    if(s==1 && d==0){
                        np = dp[i+1][1][1];
                    }
                    if(s==0){
                        np = dp[i+1][0][0];
                    }
                    if(s==1){
                        dp[i][s][d]=Math.max(0,Math.max(p,np));
                    }
                    else{
                        dp[i][s][d]=Math.max(p,np);
                    }
                }
            }
        }
        return dp[0][0][0];
    }
}