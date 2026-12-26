class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            int len = stack.length();
            if (len > 0) {
                int diff = Math.abs(stack.charAt(len - 1) - curr);
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(len - 1);
                    continue;
                }
            }
            stack.append(curr);
        }
        return stack.toString();
    }
}