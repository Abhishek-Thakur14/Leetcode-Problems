class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]); // no replacement needed

            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1); // replace nums[i] to extend left run
            }
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1); // replace nums[i] to extend right run
            }
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]); // bridge both runs
            }
        }

        return ans;
    }
}