public class FindMissingNumIn2DArray {
    static int[][]  matrix = {{1,3,4,5},{10,14,11,12},{2,6,8,9},{0,13,15,16}};
    public static void main(String[] args) {
        int[][] updatedMatrix = findMissingNum(matrix);
        // Print the updated matrix
        System.out.println("Matrix after setting the missing number:");
        for (int[] row : updatedMatrix) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    static int[][] findMissingNum(int[][] matrix)
    {
        if(matrix.length == 0)
        {
            return matrix;
        }
        int expectedSum = 136;
        int actualSum = 0;
        int missingNum = 0;

        for(int i = 0; i < matrix.length; i++)
        {
            for(int j = 0; j < matrix[i].length; j++)
            {
                if(matrix[i][j] != 0)
                {
                    actualSum += matrix[i][j];
                }
            }
        }
        missingNum = expectedSum - actualSum;

        for(int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][j] = missingNum;
                    return matrix;
                }
            }
        }

        return matrix;
    }
}
