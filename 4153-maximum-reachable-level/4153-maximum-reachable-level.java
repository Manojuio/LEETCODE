class Solution {
    public int maxLevel(int x, int fr, int sr, int t) {
        while (x < 100) {
            int cost = (x < 70) ? fr : sr;
            if (t < cost) {
                break;
            }
            t -= cost;
            x++;
        }
        return x;
    }
}