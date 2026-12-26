class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101]; // Bulbs are numbered 1 to 100

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb]; // Toggle the bulb's state
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i); // Iterating 1..100 keeps it sorted
            }
        }

        return result;
    }
}