class Solution {
    class Dsu {
        int[] p;
        int[] r;

        Dsu(int n) {
            p = new int[n];
            r = new int[n];
            for (int i = 0; i < n; i++) {
                p[i] = i;
                r[i] = 0;
            }
        }

        int find(int u) {
            if (p[u] == u)
                return u;
            return p[u] = find(p[u]);
        }

        void union(int u, int v) {
            int pu = find(u);
            int pv = find(v);
            if (pu == pv)
                return;
            if (r[pu] < r[pv])
                p[pu] = pv;
            else if (r[pv] > r[pu])
                p[pv] = pu;
            else {
                p[pv] = pu;
                r[pu]++;
            }

        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        Dsu ds = new Dsu(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int ru = ds.find(u);
            int rv = ds.find(v);
            if (ru == rv) {
                ans[i] = true;

                continue;
            }
            boolean valid = true;
            for (int[] r : restrictions) {
                int x = r[0];
                int y = r[1];
                if ((ds.find(x) == ru && ds.find(y) == rv) ||
                        (ds.find(x) == rv && ds.find(y) == ru)) {
                    valid = false;
                    break;
                }

            }
            if (valid) {
                ds.union(u, v);
            }
            ans[i] = valid;

        }

        return ans;
    }
}