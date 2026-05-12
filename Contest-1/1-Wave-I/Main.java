import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input for rows and cols
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        // Create 2d array with dimension: rows x cols
        int[][] matrix = new int[rows][cols];

        // Take input for the 2d array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // =========================
        // Logic
        // =========================
        // Iterate in a wave pattern
        // first row (rowIdx = 0) = left to right
        // second row (rowIdx = 1) = right to left
        // third row (rowIdx = 2) = left to right (again)
        // fourth row (rowIdx = 3) = right to left
        // this continues until the last row
        //
        // We can see a pattern here:
        // rowIdx is even -> left to right
        // rowIdx is odd -> right to left

        // Iterating all rows of the matrix
        for (int rowIdx = 0; rowIdx < rows; rowIdx++) {
            if (isEven(rowIdx)) {
                // travelling left to right in a row
                for (int colIdx = 0; colIdx < cols; colIdx++) {
                    System.out.print(matrix[rowIdx][colIdx] + " ");
                }
            } else {
                // travelling right to left in a row
                for (int colIdx = cols - 1; colIdx >= 0; colIdx--) {
                    System.out.print(matrix[rowIdx][colIdx] + " ");
                }
            }
        }
    }

    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        }
        return false;
    }
}
