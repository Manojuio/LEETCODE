class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = shifts.length;
        long[] p = new long[n];
        p[0] = shifts[0];
        for (int i = 1; i < n; i++) {
            p[i] = p[i - 1] + shifts[i];
        }
        StringBuilder sb = new StringBuilder();
        p[0] = p[n - 1];
        long d = p[0];
        char c = (char) ('a' + (s.charAt(0) - 'a' + d % 26) % 26);
        sb.append(c);
        for (int i = 1; i < n; i++) {
         
            p[i]= p[i - 1] - shifts[i - 1];
          long dt = p[i];
            char ch = (char) ('a' + (s.charAt(i) - 'a' + dt % 26) % 26);
            sb.append(ch);
        }
        return sb.toString();
    }
}