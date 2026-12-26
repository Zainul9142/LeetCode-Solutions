class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long total = 0;
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        stack.clear();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        return total;
    }
}