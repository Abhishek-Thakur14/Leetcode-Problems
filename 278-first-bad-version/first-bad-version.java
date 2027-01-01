/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    /**
     * Finds the first bad version using the binary search template.
     * Feasible condition: isBadVersion(mid) returns true
     */
    public int firstBadVersion(int n) {
        // Binary search template
        int left = 1;
        int right = n;
        int firstTrueIndex = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Feasible: is this version bad?
            if (isBadVersion(mid)) {
                firstTrueIndex = mid;
                right = mid - 1;  // Search for earlier bad version
            } else {
                left = mid + 1;
            }
        }

        return firstTrueIndex;
    }
}
