class Solution {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> h = new PriorityQueue<>();
        int m = 1_000_000_007;
        for (int i : nums) {
            h.offer(i);
        }
        while (!h.isEmpty() && k > 0) {

            int cur = h.poll();
            cur++;
            k--;
            h.offer(cur);

        }
        long ans = 1;
        while (!h.isEmpty()) {
            ans = (ans * h.poll())%m;
        }
        return (int)ans;

    }
}