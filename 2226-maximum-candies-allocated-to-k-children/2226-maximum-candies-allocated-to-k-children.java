class Solution {
    public int maximumCandies(int[] piles, long h) {
         int n = piles.length;
        int l = 1;
        int mx = piles[0];
        for (int i = 0; i < n; i++) {
            mx = Math.max(mx, piles[i]);
        }
        int r = mx;
        while (l <= r) {
            int m = (l + r) / 2;
            if (f(piles, m) >= h) {
                l = m + 1;
            }

            else {
                r = m - 1;
            }
        }
        return r;
    }

    public long f(int[] p, int m) {
        long ts = 0;
        for (int i = 0; i < p.length; i++) {
            ts += p[i] / m;
        }
        return ts;

    }
}