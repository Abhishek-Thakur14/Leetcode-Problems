class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // Build a string by concatenating words from the array
        StringBuilder concatenatedString = new StringBuilder();
      
        // Iterate through each word in the words array
        for (String word : words) {
            // Append current word to the concatenated string
            concatenatedString.append(word);
          
            // If concatenated string exceeds target string length, it cannot be a match
            if (concatenatedString.length() > s.length()) {
                return false;
            }
          
            // If concatenated string has same length as target string, check if they are equal
            if (concatenatedString.length() == s.length()) {
                return s.equals(concatenatedString.toString());
            }
        }
      
        // If we've used all words but haven't reached the target string length, return false
        return false;
    }
}
