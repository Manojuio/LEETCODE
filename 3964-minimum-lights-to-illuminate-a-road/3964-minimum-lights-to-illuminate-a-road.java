class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int activeLights = 0;
        int added = 0;
        int i = 0;

        while (i < n) {
            activeLights += diff[i];

            if (activeLights == 0) {
                added++;
                if (i + 1 < n) {
                    activeLights += diff[i + 1];
                }
                if (i + 2 < n) {
                    activeLights += diff[i + 2];
                }
                i += 3;
            } else {
                i++;
            }
        }

        return added;
    }
}