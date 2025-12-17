import java.util.HashSet;
import java.util.Set;

public class BlackCellsInBlocks {
    
    public static int[] countBlackBlocks(int m, int n, int[][] coordinates) {
        boolean[][] grid = new boolean[m][n];
        int[] result = new int[5]; // Count of blocks with 0, 1, 2, 3, 4 black cells
        
        // Mark black cells on the grid
        for (int[] coordinate : coordinates) {
            int x = coordinate[0];
            int y = coordinate[1];
            if (x < m && y < n) {
                grid[x][y] = true;
            }
        }
        
        // Check each possible block
        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                int blackCount = 0;
                
                // Count blacks in the 2x2 block
                if (grid[i][j]) blackCount++;
                if (grid[i + 1][j]) blackCount++;
                if (grid[i][j + 1]) blackCount++;
                if (grid[i + 1][j + 1]) blackCount++;
                
                // Increment the corresponding count
                if (blackCount >= 0 && blackCount <= 4) {
                    result[blackCount]++;
                }
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        int m = 3;
        int n = 3;
        int[][] coordinates = {{0, 0}};
        
        int[] result = countBlackBlocks(m, n, coordinates);
        
        // Print the result
        for (int count : result) {
            System.out.print(count + " ");
        }
    }
}