class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] ==
                (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] ==
                (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {

            // Change an element at either end
            if (i > 0)
                ans = Math.max(ans, left[i - 1] + 1);

            if (i < n - 1)
                ans = Math.max(ans, right[i + 1] + 1);

            // Change an element in the middle
            if (i > 0 && i < n - 1) {
                long gap = (long) nums[i + 1] - nums[i - 1];

                if (gap % 2 != 0) continue;

                long d = gap / 2;

                int l = 1;
                int r = 1;

                if (i >= 2 &&
                    (long) nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                if (i + 2 < n &&
                    (long) nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return ans;
    }
}