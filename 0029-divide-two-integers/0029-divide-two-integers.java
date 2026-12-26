class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        boolean negative = (dividend < 0) ^ (divisor < 0);
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        long result = 0;
        for (int shift = 31; shift >= 0; shift--) {
            if ((a >> shift) >= b) {
                a -= (b << shift);
                result += (1L << shift);
            }
        }
        return negative ? (int) -result : (int) result;
    }
}
