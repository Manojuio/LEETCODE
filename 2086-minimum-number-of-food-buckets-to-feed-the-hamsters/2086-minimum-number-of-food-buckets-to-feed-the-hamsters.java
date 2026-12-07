class Solution {

    public int minimumBuckets(String s) {
        int n = s.length();
        if(n==1 && s.charAt(0)=='H') return -1;
         if(n==1 && s.charAt(0)=='.') return 0;
        if (n >= 2) {
            if (s.charAt(0) == 'H' && s.charAt(1) == 'H') {
                return -1;
            }
            if (s.charAt(n - 1) == 'H' && s.charAt(n - 2) == 'H') {
                return -1;
            }
        }
        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i) == 'H') {
                if (s.charAt(i - 1) == 'H' && s.charAt(i + 1) == 'H') {
                    return -1;
                }
            }
        }
        return f(0, s);
    }

    public int f(int i, String s) {
        int n = s.length();
        if (i >= n) {
            return 0;
        }
        if (s.charAt(i) == 'H') {
            if (i + 1 < n && s.charAt(i + 1) == '.') {
                return 1 + f(i + 3, s);
            } else if (i > 0 && s.charAt(i - 1) == '.') {
                return 1 + f(i + 1, s);
            }
        }
        return f(i + 1, s);

    }
}