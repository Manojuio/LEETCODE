class Solution {
    public int minimumOperationsToMakeEqual(int x, int y) {
        return f(x, y);
    }

    public int f(int x, int y) {
        if (x <= y) {
            return y - x;
        }

        int ans = x - y;

        // Previous multiple of 5
        int dec5 = x % 5;
        ans = Math.min(ans,
            dec5 + 1 + f((x - dec5) / 5, y));

        // Next multiple of 5
        int inc5 = (5 - x % 5) % 5;
        ans = Math.min(ans,
            inc5 + 1 + f((x + inc5) / 5, y));

        // Previous multiple of 11
        int dec11 = x % 11;
        ans = Math.min(ans,
            dec11 + 1 + f((x - dec11) / 11, y));

        // Next multiple of 11
        int inc11 = (11 - x % 11) % 11;
        ans = Math.min(ans,
            inc11 + 1 + f((x + inc11) / 11, y));

        return ans;
    }
}