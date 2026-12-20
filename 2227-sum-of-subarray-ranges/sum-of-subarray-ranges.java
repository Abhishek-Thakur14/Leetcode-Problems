class Solution {
    /**
     * Calculates the sum of all subarray ranges.
     * Range of a subarray is defined as the difference between its maximum and minimum elements.
     * 
     * @param nums the input array of integers
     * @return the sum of ranges for all possible subarrays
     */
    public long subArrayRanges(int[] nums) {
        long totalSum = 0;
        int arrayLength = nums.length;
      
        // Iterate through each possible starting position of subarrays
        for (int startIndex = 0; startIndex < arrayLength - 1; startIndex++) {
            // Initialize min and max with the current starting element
            int minValue = nums[startIndex];
            int maxValue = nums[startIndex];
          
            // Extend the subarray by including elements one by one
            for (int endIndex = startIndex + 1; endIndex < arrayLength; endIndex++) {
                // Update min and max values for the current subarray
                minValue = Math.min(minValue, nums[endIndex]);
                maxValue = Math.max(maxValue, nums[endIndex]);
              
                // Add the range (max - min) of current subarray to the total sum
                totalSum += (maxValue - minValue);
            }
        }
      
        return totalSum;
    }
}
