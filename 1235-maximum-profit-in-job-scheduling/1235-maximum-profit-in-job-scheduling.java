class Solution {
    
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
       int n = startTime.length;

       int[][] j = new int[n][3];
       int[]dp = new int[n];
       Arrays.fill(dp,-1);
       for(int i = 0;i<n;i++){
        j[i][0]=startTime[i];
        j[i][1]=endTime[i];
        j[i][2]=profit[i];
       }
       Arrays.sort(j,(a,b)->Integer.compare(a[0],b[0]));
       return f(0,j,dp);
    }
    public int f(int i,int[][]j,int[]dp){
        if(i>=j.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int skip = f(i+1,j,dp);
        int l = i+1;
        int h = j.length-1;
        int ni = j.length;
        while(l<=h){
            int m = l+(h-l)/2;
            if(j[m][0]>=j[i][1]){
                ni = m;
                h = m-1;
            }else{
                l = m+1;
            }
        }
        int t = j[i][2]+f(ni,j,dp);
        return dp[i]=Math.max(skip,t);
    }
}