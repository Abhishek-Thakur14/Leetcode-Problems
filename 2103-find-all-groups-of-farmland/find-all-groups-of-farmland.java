class Solution {
    public int[][] findFarmland(int[][] land) {
        // List to store all farmland coordinates
        List<int[]> farmlands = new ArrayList<>();
      
        // Get dimensions of the land grid
        int rows = land.length;
        int cols = land[0].length;
      
        // Iterate through each cell in the grid
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Skip if current cell is not farmland (0)
                if (land[row][col] == 0) {
                    continue;
                }
              
                // Skip if current cell is not the top-left corner of a farmland group
                // Check if there's farmland to the left
                if (col > 0 && land[row][col - 1] == 1) {
                    continue;
                }
                // Check if there's farmland above
                if (row > 0 && land[row - 1][col] == 1) {
                    continue;
                }
              
                // Found top-left corner of a farmland group
                // Now find the bottom-right corner
                int bottomRow = row;
                int rightCol = col;
              
                // Extend downward to find the bottom boundary
                while (bottomRow + 1 < rows && land[bottomRow + 1][col] == 1) {
                    bottomRow++;
                }
              
                // Extend rightward to find the right boundary
                while (rightCol + 1 < cols && land[bottomRow][rightCol + 1] == 1) {
                    rightCol++;
                }
              
                // Add the farmland coordinates [top-left row, top-left col, bottom-right row, bottom-right col]
                farmlands.add(new int[] {row, col, bottomRow, rightCol});
            }
        }
      
        // Convert list to 2D array and return
        return farmlands.toArray(new int[farmlands.size()][4]);
    }
}
