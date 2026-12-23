class Solution {
    public long appealSum(String s) {
        // Total sum of appeal values for all substrings
        long totalAppealSum = 0;
      
        // Running sum of appeal values ending at current position
        long currentAppealSum = 0;
      
        // Array to store the last seen position of each character ('a' to 'z')
        // Initialize all positions to -1 (character not seen yet)
        int[] lastPositionOfChar = new int[26];
        Arrays.fill(lastPositionOfChar, -1);
      
        // Iterate through each character in the string
        for (int currentIndex = 0; currentIndex < s.length(); ++currentIndex) {
            // Convert character to index (0-25 for 'a'-'z')
            int charIndex = s.charAt(currentIndex) - 'a';
          
            // Calculate contribution of current character to appeal sum
            // The number of new substrings that include this character
            // equals (currentIndex - lastPositionOfChar[charIndex])
            currentAppealSum += currentIndex - lastPositionOfChar[charIndex];
          
            // Add current appeal sum to total
            // This represents appeal values of all substrings ending at currentIndex
            totalAppealSum += currentAppealSum;
          
            // Update the last seen position of current character
            lastPositionOfChar[charIndex] = currentIndex;
        }
      
        return totalAppealSum;
    }
}
