class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] a = new int[2];
        int ans = 0;
        for(int i = 0;i<m;i++){
            
            int val= 0;
            
            for(int j = 0;j<n;j++){
                if(mat[i][j]==1){
                    val++;
                }
            }
            if(val>ans){
                ans = val;
                a[0]=i;
                a[1]=val;
            }
        }
        return a;
    }
}