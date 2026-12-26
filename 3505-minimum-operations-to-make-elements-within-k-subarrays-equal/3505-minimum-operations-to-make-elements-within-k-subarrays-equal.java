import java.util.Arrays;
import java.util.TreeMap;

class Solution {
    private static class BalancedMedianTracker {
        private final TreeMap<Integer, Integer> left = new TreeMap<>();
        private final TreeMap<Integer, Integer> right = new TreeMap<>();
        private int leftSize = 0;
        private int rightSize = 0;
        private long leftSum = 0;
        private long rightSum = 0;
        private final int kLeft;

        public BalancedMedianTracker(int windowSize) {
            this.kLeft = (windowSize + 1) / 2;
        }

        private void add(TreeMap<Integer, Integer> map, int val) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        private void remove(TreeMap<Integer, Integer> map, int val) {
            int count = map.get(val);
            if (count == 1) {
                map.remove(val);
            } else {
                map.put(val, count - 1);
            }
        }

        public void insert(int val) {
            if (leftSize == 0 || val <= left.lastKey()) {
                add(left, val);
                leftSum += val;
                leftSize++;
            } else {
                add(right, val);
                rightSum += val;
                rightSize++;
            }
            balance();
        }

        public void erase(int val) {
            if (left.containsKey(val)) {
                remove(left, val);
                leftSum -= val;
                leftSize--;
            } else {
                remove(right, val);
                rightSum -= val;
                rightSize--;
            }
            balance();
        }

        private void balance() {
            while (leftSize > kLeft) {
                int val = left.lastKey();
                remove(left, val);
                leftSum -= val;
                leftSize--;

                add(right, val);
                rightSum += val;
                rightSize++;
            }

            while (leftSize < kLeft && rightSize > 0) {
                int val = right.firstKey();
                remove(right, val);
                rightSum -= val;
                rightSize--;

                add(left, val);
                leftSum += val;
                leftSize++;
            }
        }

        public long getCost() {
            long median = left.lastKey();
            return (median * leftSize - leftSum) + (rightSum - median * rightSize);
        }
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        int m = n - x + 1;
        long[] cost = new long[m];

        BalancedMedianTracker tracker = new BalancedMedianTracker(x);

        for (int i = 0; i < n; i++) {
            tracker.insert(nums[i]);
            if (i >= x) {
                tracker.erase(nums[i - x]);
            }
            if (i >= x - 1) {
                cost[i - x + 1] = tracker.getCost();
            }
        }

        long[][] dp = new long[k + 1][n + 1];
        for (int j = 1; j <= k; j++) {
            Arrays.fill(dp[j], Long.MAX_VALUE / 2);
        }

        for (int j = 1; j <= k; j++) {
            for (int i = j * x; i <= n; i++) {
                dp[j][i] = dp[j][i - 1];
                long take = dp[j - 1][i - x] + cost[i - x];
                if (take < dp[j][i]) {
                    dp[j][i] = take;
                }
            }
        }

        return dp[k][n];
    }
}