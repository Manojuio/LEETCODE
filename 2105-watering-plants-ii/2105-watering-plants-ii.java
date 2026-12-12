class Solution {
    public int minimumRefill(int[] plants, int capacityA, int capacityB) {
        int n = plants.length;
        int a = capacityA;
        int b = capacityB;
        int i = 0;
        int j = n - 1;
        int ans = 0;
        while (i < j ) {
           
            if (plants[i] <= a) {
                a = a - plants[i];
                i++;
            } else if (plants[i] > a) {
                a = capacityA;
                a -= plants[i];
                ans++;
                i++;
            }
            if (plants[j] <= b) {
                b = b - plants[j];
                j--;
            } else if (plants[j] > b) {
                b = capacityB;
                b -= plants[j];
                ans++;
                j--;
            }

        }
         if (i == j) {
                if (a >= b) {
                    if (plants[i] <= a) {
                        a = a - plants[i];
                        i++;
                    }

                    else if (plants[i] > a) {
                        a = capacityA;
                        a -= plants[i];
                        ans++;
                        i++;
                    }
                }

                else if (a < b) {
                    if (plants[j] <= b) {
                        b = b - plants[j];
                        j--;
                    } else if (plants[j] > b) {
                        b = capacityB;
                        b -= plants[j];
                        ans++;
                        j--;
                    }
                }
            }
        return ans;
    }
}