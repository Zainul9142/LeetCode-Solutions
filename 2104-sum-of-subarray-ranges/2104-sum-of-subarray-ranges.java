import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumContributions(nums, true) - sumContributions(nums, false);
    }

    private long sumContributions(int[] nums, boolean isMax) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || (isMax ? nums[stack.peek()] < nums[i] : nums[stack.peek()] > nums[i]))) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }
        return total;
    }
}
