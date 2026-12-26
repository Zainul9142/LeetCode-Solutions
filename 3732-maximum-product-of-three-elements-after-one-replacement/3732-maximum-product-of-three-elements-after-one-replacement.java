class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;
        for (int x : nums) {
            long ax = Math.abs((long) x);
            if (ax >= max1) {
                max2 = max1;
                max1 = ax;
            } else if (ax > max2) {
                max2 = ax;
            }
        }
        return max1 * max2 * 100000L;
    }
}
