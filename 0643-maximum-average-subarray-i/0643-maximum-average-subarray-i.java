class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l = 0, r = 0;
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        while (r < nums.length) {
            currSum += nums[r];

            if (r >= k - 1) {
                maxSum = Math.max(maxSum, currSum);
                currSum -= nums[l];
                l++;
            }
            r++;
        }

        return (double) maxSum / k;
    }
}