class Solution {
    public int maxProduct(int[] nums) {
        int currentMax = nums[0];
        int currentMin = nums[0];
        int maxProd = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int n = nums[i];
            int temp = currentMax;

            currentMax = Math.max(n, Math.max(temp * n, currentMin * n));
            currentMin = Math.min(n, Math.min(temp * n, currentMin * n));
            maxProd = Math.max(maxProd, currentMax);
        }

        return maxProd;
    }
}