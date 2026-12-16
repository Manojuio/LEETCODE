class Solution {
    public void rotate(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i; j < matrix[0].length; j++) {
                if(i==j) continue;
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        int n = matrix.length;
          int l=0;
          int r=matrix.length-1;
          while(l<r){
            for(int i = 0;i<n;i++){
                int t = matrix[i][l];
                matrix[i][l] = matrix[i][r];
                matrix[i][r]  = t;
            }
            l++;
            r--;
          }
          
        
    }
    public boolean findRotation(int[][] mat, int[][] target) {
        int n = mat.length;
        for(int i = 0;i<4;i++ ){
            rotate(mat);
            if(Arrays.deepEquals(mat, target)){
                return true;
            }
        }
        return false;
    }
}