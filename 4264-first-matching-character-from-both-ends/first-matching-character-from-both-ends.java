class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        
        // Iterate up to the middle (inclusive, to handle odd-length strings)
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        
        return -1;
    }
}
