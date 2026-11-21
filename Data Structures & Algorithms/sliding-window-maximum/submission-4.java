class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        int[] result = new int[nums.length - k + 1];
        for (int i = 0; i < k; i++) {
            pq.offer(new int[] {nums[i], i});
        }
        for (int i = 0; i <= nums.length - k; i++) {
            if (i > 0) {
                pq.offer(new int[] {nums[i + k - 1], i + k - 1});
            }
            while (pq.peek()[1] < i) {
                pq.poll();
            }
            result[i] = pq.peek()[0];
        }
        return result;
    }
}