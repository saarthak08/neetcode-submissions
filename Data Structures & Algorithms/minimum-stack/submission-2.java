class MinStack {
    private ArrayDeque<Integer> stack;
    private ArrayDeque<Integer> minStack;
    public MinStack() {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    public void push(int val) {
        stack.offerFirst(val);
        if (minStack.isEmpty() || val <= minStack.peekFirst()) {
            minStack.offerFirst(val);
        }
    }

    public void pop() {
        int num = stack.pollFirst();
        if (num == minStack.peekFirst()) {
            minStack.pollFirst();
        }
    }

    public int top() {
        return stack.peekFirst();
    }

    public int getMin() {
        return minStack.peekFirst();
    }
}
