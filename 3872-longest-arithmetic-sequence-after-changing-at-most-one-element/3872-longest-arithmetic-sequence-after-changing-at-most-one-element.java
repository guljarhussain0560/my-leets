class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n == 3 &&
            ((long) nums[2] - nums[0]) % 2 != 0
            ? 3 : n;

        int ans = 3;
        int l = 0;

        while (l < n - 1) {
            long d = (long) nums[l + 1] - nums[l];
            int r = l + 1;

            // Find the current arithmetic run
            while (r + 1 < n &&
                   (long) nums[r + 1] - nums[r] == d) {
                r++;
            }

            // Extend by changing one endpoint
            ans = Math.max(ans, Math.min(n, r - l + 2));

            // Change the next element and connect both runs
            if (r + 2 < n &&
                (long) nums[r + 2] - nums[r] == 2 * d) {

                int k = r + 2;

                while (k + 1 < n &&
                       (long) nums[k + 1] - nums[k] == d) {
                    k++;
                }

                ans = Math.max(ans, k - l + 1);
            }

            // Change the preceding element
            if (l >= 2 &&
                (long) nums[l] - nums[l - 2] == 2 * d) {

                int k = l - 2;

                while (k > 0 &&
                       (long) nums[k] - nums[k - 1] == d) {
                    k--;
                }

                ans = Math.max(ans, r - k + 1);
            }

            if (ans == n) return n;

            l = r;
        }

        return ans;
    }
}