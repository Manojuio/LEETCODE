class Solution {
    int[][] events;
    int[][] transitionCost;
     int[] decay;
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        this.events = events;
        this.transitionCost = transitionCost;
        this.decay = decay;
        long ans = Long.MIN_VALUE / 2;
        long dp[][][] = new long[events.length][3][events.length];
        for(int i = 0;i<events.length;i++){
            for(int j=0;j<3;j++){
                for(int k = 0;k<events.length;k++){
                    dp[i][j][k] = Long.MIN_VALUE;
                }
            }
        }
        for(int i = 0;i<3;i++){
         ans = Math.max(ans, events[0][i]+f(1,i,1,dp));
        }
        return ans;
    }
    public long f(int i,int p,int k ,long[][][]dp){
        if(i==events.length) return 0;
        if(dp[i][p][k]!=Long.MIN_VALUE) return dp[i][p][k];
        long pe=0;
        long s = Long.MIN_VALUE;
        for(int j=0 ;j<3;j++){
            if(j==p){
                pe = decay[j]*k;
                s = Math.max(s,events[i][j]-pe+f(i+1,j,k+1,dp));
            }
            else{
                pe = transitionCost[p][j];
                 s = Math.max(s,events[i][j]-pe+f(i+1,j,1,dp));
            }
        }
        return dp[i][p][k] = s ;
    }
}