class Solution {
    int m = 0;

    public int maxCompatibilitySum(int[][] students, int[][] mentors) {
        m = students.length;
        boolean vis[] = new boolean[m];
        return f(0, students, mentors, vis);
    }

    public int f(int i, int[][] s, int[][] me, boolean[] vis) {
        int n = s[0].length;
        if (i == m)
            return 0;
        int ms = 0;
        for (int j = 0; j < m; j++) {
            
            if (!vis[j]) {
                vis[j] = true;
                int sc = 0;

                for (int k = 0; k < n; k++) {
                    if (s[i][k] == me[j][k]) {
                        sc++;
                    }
                }

                ms = Math.max(ms, sc + f(i + 1, s, me, vis));
                vis[j] = false;
            }
        }
        return ms;
    }
}
