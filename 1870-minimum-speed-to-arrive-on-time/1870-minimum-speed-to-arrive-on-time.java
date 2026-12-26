class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        int n = dist.length;
        if (hour <= n - 1) {
            return -1;
        }

        int l = 1;
        int r = 10_000_000;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (f(dist, m) > hour) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return l;
    }

    public double f(int[] p, int m) {
        double ts = 0;
        for (int i = 0; i < p.length - 1; i++) {
            ts += (p[i] + m - 1) / m;
        }
        ts += (double) p[p.length - 1] / m;
        return ts;
    }
}