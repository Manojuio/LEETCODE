class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> mat) {
        LinkedHashMap<Integer, List<Integer>> mp = new LinkedHashMap<>();
        int m = mat.size();
        int s =0;
        for(int i =0;i<m;i++){
            int n = mat.get(i).size();
            for(int j = 0;j<n;j++){
                s++;
            }
        }
        int[] a = new int[s];
        int t = 0;
        for (int i = 0; i < m; i++) {
            int n = mat.get(i).size();
            for (int j = 0; j < n; j++) {
                int k = i + j;
                if (!mp.containsKey(k)) {
                    mp.put(k, new ArrayList<>());
                }
                mp.get(k).add(mat.get(i).get(j));
                
            }
        }
        for(int k:mp.keySet()){
            List<Integer> l = mp.get(k);
            Collections.reverse(l);
            for(int val:l){
                a[t++]= val;
            }
        }
        return a;
    }
}