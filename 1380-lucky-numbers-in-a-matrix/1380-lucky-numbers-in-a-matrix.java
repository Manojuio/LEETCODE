class Solution {
    public List<Integer> luckyNumbers(int[][] mat) {
        int m= mat.length;
        int n = mat[0].length;
        List<Integer> ls = new ArrayList<>();
        int min,col;
        for(int i =0;i<m;i++){
            min = mat[i][0];
            col = 0;
            for(int j =0;j<n;j++){
                if(min>mat[i][j]){
                    min = mat[i][j];
                    col  = j;
                }
            }
            boolean f = true;
            for(int k = 0;k<m;k++){
                if(mat[k][col]>min){
                    f = false;
                    break;
                }
            }
            if(f){
                ls.add(min);
            }

        }
        return ls;

    }
}