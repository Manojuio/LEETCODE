class Solution {
    public int minimizedMaximum(int h, int[] piles) {
        int n = piles.length;
        int l = 1;
        int mx = piles[0];
        for (int i = 0; i < n; i++) {
            mx = Math.max(mx, piles[i]);
        }
        int r = mx;
        while (l <= r) {
            int m = (l + r) / 2;
            if (f(piles, m) > h) {
                l = m + 1;
            }

            else {
                r = m - 1;
            }
        }
        return l;
    }

    public int f(int[] p, int m) {
        int ts = 0;
        for (int i = 0; i < p.length; i++) {
            ts += Math.ceil((p[i] + m - 1L) / m);
        }
        return ts;

    }
}
