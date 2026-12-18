
class Solution {
    public String categorizeBox(int l, int w, int he, int ma) {
        boolean b = l >= 10000 || w >= 10000 || he >= 10000 || (long) l * w * he >= 1_000_000_000L;
        boolean h = ma >= 100;

        if (b && h)
            return "Both";
        if (b)
            return "Bulky";
        if (h)
            return "Heavy";
        return "Neither";
    }
}
