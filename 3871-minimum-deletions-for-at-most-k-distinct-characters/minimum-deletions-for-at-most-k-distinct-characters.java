class Solution {
    public int minDeletion(String s, int k) {
        // Create an array to count frequency of each character (26 lowercase letters)
        int[] characterFrequency = new int[26];
      
        // Count the frequency of each character in the string
        for (char currentChar : s.toCharArray()) {
            characterFrequency[currentChar - 'a']++;
        }
      
        // Sort the frequency array in ascending order
        Arrays.sort(characterFrequency);
      
        // Calculate minimum deletions needed
        // We keep the k most frequent characters and delete all others
        int minimumDeletions = 0;
        for (int i = 0; i + k < 26; i++) {
            // Add frequencies of characters that will be deleted
            // These are the (26 - k) least frequent characters
            minimumDeletions += characterFrequency[i];
        }
      
        return minimumDeletions;
    }
}
