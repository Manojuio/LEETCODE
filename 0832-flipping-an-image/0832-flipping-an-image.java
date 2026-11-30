class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n = image.length;
        int m = image[0].length;
        for (int i = 0; i < n; i++) {
            int[] a = image[i];
            image[i] = rev(a);
            for (int j = 0; j < m; j++) {
                if (image[i][j] == 1) {
                    image[i][j] = 0;
                } else {
                    image[i][j] = 1;
                }
            }

        }
        return image;
    }
    public int[] rev(int[]a){
        int l =0;
        int h = a.length-1;
        while(l<h){
            int t = a[l];
            a[l]=a[h];
            a[h]=t;
            l++;
            h--;
        }
        return a;
    }
}