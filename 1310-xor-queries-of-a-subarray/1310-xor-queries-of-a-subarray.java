class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int n = arr.length;
        int m = queries.length;
        int[] p = new int[n];
         int[] ans = new int[m];
         int k = 0;
        p[0]= arr[0];
        for(int i=1;i<n;i++){
            p[i]=p[i-1]^arr[i];
        }
        for(int i= 0;i<m;i++){
           int l = queries[i][0];
           int r = queries[i][1];
           ans[i]=(l==0)?p[r]:p[r]^p[l-1];
        }
        return ans;
    }
}