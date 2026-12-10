class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int arrayLength = nums.length;
      
        // Create a map to store value -> index mapping for O(1) lookup
        Map<Integer, Integer> valueToIndexMap = new HashMap<>(arrayLength);
      
        // Initialize the map with original array values and their indices
        for (int i = 0; i < arrayLength; ++i) {
            valueToIndexMap.put(nums[i], i);
        }
      
        // Process each operation to replace values in the array
        for (int[] operation : operations) {
            int oldValue = operation[0];
            int newValue = operation[1];
          
            // Get the index of the value to be replaced
            int index = valueToIndexMap.get(oldValue);
          
            // Update the value in the array
            nums[index] = newValue;
          
            // Update the map: add new value mapping and remove old one
            valueToIndexMap.put(newValue, index);
            valueToIndexMap.remove(oldValue);
        }
      
        return nums;
    }
}
