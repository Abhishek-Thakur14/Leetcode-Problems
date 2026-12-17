class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // L[i]: longest arithmetic subarray ending at i
        int[] L = new int[n];
        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
        }

        // R[i]: longest arithmetic subarray starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, L[i]); // no replacement needed

            // Option 1: replace nums[i] to extend the left run
            if (i >= 1) ans = Math.max(ans, L[i - 1] + 1);

            // Option 2: replace nums[i] to extend the right run
            if (i + 1 < n) ans = Math.max(ans, R[i + 1] + 1);

            // Option 3: replace nums[i] to join left and right runs
            if (i >= 1 && i + 1 < n) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int d = gap / 2;
                    int left = (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                    int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }
        return ans;
    }
}