
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;

        int[] result = new int[n];

        int left = 0;
        int right = n - 1;
        int index = n - 1;

        while (left <= right) {
            int l = nums[left] * nums[left];
            int r = nums[right] * nums[right];

            if (l > r) {
                result[index] = l;
                left++;
            } else {
                result[index] = r;
                right--;
            }

            index--;
        }

        return result;
    }
}
