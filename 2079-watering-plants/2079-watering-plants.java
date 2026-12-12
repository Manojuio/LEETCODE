class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int n = plants.length;
        int c = capacity;
        int steps = 0;
        int i = 0;
        while (i < n) {
            if (plants[i] <= c) {
                steps += 1;
                c -= plants[i];
                i++;
            } else if (plants[i] > c) {
                c = capacity;
                steps += 2 * i +1;
                c -= plants[i];
                i++;

            }
        }
        return steps;
    }
}