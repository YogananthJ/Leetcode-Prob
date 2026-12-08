class Solution {
    public int minimumAverageDifference(int[] nums) {
        int result = 0;
        int min = Integer.MAX_VALUE;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long a = 0;

        for (int i = 0; i < nums.length; i++) {
            a += nums[i];

            long b = total - a;

            int c = i + 1;
            int m = nums.length - c;

            long d = Math.abs((a / c) - (m == 0 ? 0 : b / m));

            if (d < min) {
                min = (int) d;
                result = i;
            }
        }

        return result;
    }
}