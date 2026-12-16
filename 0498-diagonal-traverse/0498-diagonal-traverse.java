class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        HashMap<Integer, List<Integer>> mp = new HashMap<>();
        int m = mat.length;
        int n = mat[0].length;
        int[] a = new int[m*n];
        int t = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int k = i + j;
                if (!mp.containsKey(k)) {
                    mp.put(k, new ArrayList<>());
                }
                mp.get(k).add(mat[i][j]);
                
            }
        }
        for(int k:mp.keySet()){
            List<Integer> l = mp.get(k);
            if(k%2==0){
                Collections.reverse(l);
            }
            for(int val:l){
                a[t++]= val;
            }
        }
        return a;

    }
}