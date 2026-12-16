class Solution {
    class Pair {
        int num;
        int index;
        public Pair(int num, int index) {
            this.num = num;
            this.index = index;
        }
    }
    public int[] dailyTemperatures(int[] temperatures) {
        ArrayDeque<Pair> stack = new ArrayDeque<>();
        int[] results = new int[temperatures.length];
        for (int i = temperatures.length - 1; i >= 0; i--) {
            int temp = temperatures[i];
            while (!stack.isEmpty() && stack.peekFirst().num <= temp) {
                stack.pollFirst();
            }
            if (stack.isEmpty()) {
                results[i] = 0;
            } else {
                results[i] = stack.peekFirst().index - i;
            }
            stack.offerFirst(new Pair(temp, i));
        }
        return results;
    }
}
