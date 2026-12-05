class Solution {
    class Ds {

        int[] p = new int[26];

        Ds() {

            for (int i = 0; i < 26; i++) {
                p[i] = i;

            }
        }

        int fup(int node) {
            if (p[node] == node)
                return node;
            return p[node] = fup(p[node]);
        }

        void union(int u, int v) {
            int pu = fup(u);
            int pv = fup(v);
            if (pu == pv)
                return;
            if (pu < pv) {
                p[pv] = pu;
            } else {
                p[pu] = pv;
            }
        }
    }

    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        Ds ds = new Ds();
        int n = s1.length();
        for (int i = 0; i < n; i++) {
            ds.union(s1.charAt(i) - 'a', s2.charAt(i)-'a');

        }
        StringBuilder st = new StringBuilder();
        for (int i = 0; i < baseStr.length(); i++) {
            int k = ds.fup(baseStr.charAt(i) - 'a');
            st.append((char) (k + 'a'));
        }
        return st.toString();
    }
}