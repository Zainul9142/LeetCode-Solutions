class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int left = 0, oddCount = 0, count = 0, prefix = 0;

        for (int right = 0; right < nums.length; right++) {
            if ((nums[right] & 1) == 1) {
                oddCount++;
                prefix = 0;
            }

            while (oddCount == k) {
                prefix++;
                if ((nums[left] & 1) == 1) {
                    oddCount--;
                }
                left++;
            }

            count += prefix;
        }

        return count;
    }
}