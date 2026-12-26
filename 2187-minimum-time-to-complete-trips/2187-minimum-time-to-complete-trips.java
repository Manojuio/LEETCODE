class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long l = 1;
        long minTime = time[0];
        for (int t : time) {
            if (t < minTime) {
                minTime = t;
            }
        }
        long h = minTime * totalTrips;

        while (l < h) {
            long m = l + (h - l) / 2;
            if (f(time, m) >= totalTrips) {
                h = m;
            } else {
                l = m + 1;
            }
        }

        return l;
    }

    private long f(int[] time, long m) {
        long trips = 0;
        for (int t : time) {
            trips += m / t;
        }
        return trips;
    }
}