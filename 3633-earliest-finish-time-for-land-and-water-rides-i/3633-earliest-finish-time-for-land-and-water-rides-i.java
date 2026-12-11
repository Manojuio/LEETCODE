class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int minFinish = Integer.MAX_VALUE;
        int n = landStartTime.length;
        int m = waterStartTime.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // Option 1: Land ride i first, then Water ride j
                int finishLandFirst = landStartTime[i] + landDuration[i];
                int startWaterSecond = Math.max(finishLandFirst, waterStartTime[j]);
                int total1 = startWaterSecond + waterDuration[j];

                // Option 2: Water ride j first, then Land ride i
                int finishWaterFirst = waterStartTime[j] + waterDuration[j];
                int startLandSecond = Math.max(finishWaterFirst, landStartTime[i]);
                int total2 = startLandSecond + landDuration[i];

                minFinish = Math.min(minFinish, Math.min(total1, total2));
            }
        }

        return minFinish;
    }
}