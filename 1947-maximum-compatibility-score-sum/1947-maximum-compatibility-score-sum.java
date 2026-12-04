class Solution {
    int mt;

    public int maxCompatibilitySum(int[][] students, int[][] mentors) {
        mt = students.length;
        boolean[] vis = new boolean[mt];
        return f(0, students, mentors, vis);

    }

    public int f(int i, int[][] s, int[][] m, boolean[] vis) {

        int n = s[0].length;
        if (i == mt)
            return 0;
        int ms = 0;
        for (int j = 0; j < mt; j++) {
            if (!vis[j]) {
                vis[j] = true;
                int sc = 0;
                for (int k = 0; k < n; k++) {
                    if (s[i][k] == m[j][k]) {
                        sc++;
                    }
                }
                ms = Math.max(ms, sc + f(i + 1, s, m, vis));
                vis[j] = false;
            }
        }
        return ms;
    }
}