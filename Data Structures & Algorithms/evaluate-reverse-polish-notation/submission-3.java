class Solution {
    public int evalRPN(String[] tokens) {
        ArrayDeque<String> stack = new ArrayDeque<>();
        for(String str: tokens) {
            if(str.equals("*") || str.equals("+") || str.equals("/") || str.equals("-")) {
                String str1 = stack.pollFirst();
                String str2 = stack.pollFirst();
                Integer int1 = Integer.parseInt(str1);
                Integer int2 = Integer.parseInt(str2);
                int result = switch(str) {
                    case "*" -> int1 * int2;
                    case "+" -> int1 + int2;
                    case "-" -> int2 - int1;
                    case "/" -> int2/int1;
                    default -> 0;
                };
                stack.offerFirst(String.valueOf(result));
            } else {
                stack.offerFirst(str);
            }
        }
        return Integer.parseInt(stack.peekFirst());
    }
}
