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
        // We need to print only the boundary elements of the matrix
        // in clockwise order starting from the top-left corner.
        //
        // Clockwise traversal consists of 4 parts:
        //
        // 1. Top row -> left to right
        // 2. Right column -> top to bottom
        // 3. Bottom row -> right to left
        // 4. Left column -> bottom to top
        //
        // Example:
        // 1 2 3 4
        // 5 6 7 8
        // 9 10 11 12
        //
        // Boundary traversal:
        // 1 2 3 4 8 12 11 10 9 5
        //
        // Important:
        // If there is only 1 row, then the top row itself is the boundary.
        // If there is only 1 column, then that column itself is the boundary.
        // We handle these cases separately to avoid printing elements twice.

        // Case 1: Matrix has only one row
        if (rows == 1) {
            for (int colIdx = 0; colIdx < cols; colIdx++) {
                System.out.print(matrix[0][colIdx] + " ");
            }
            return;
        }

        // Case 2: Matrix has only one column
        if (cols == 1) {
            for (int rowIdx = 0; rowIdx < rows; rowIdx++) {
                System.out.print(matrix[rowIdx][0] + " ");
            }
            return;
        }

        // Case 3: General case (rows > 1 and cols > 1)

        // 1. Print top row (left to right)
        for (int colIdx = 0; colIdx < cols; colIdx++) {
            System.out.print(matrix[0][colIdx] + " ");
        }

        // 2. Print right column (top to bottom)
        // Start from row 1 because top-right corner is already printed
        for (int rowIdx = 1; rowIdx < rows; rowIdx++) {
            System.out.print(matrix[rowIdx][cols - 1] + " ");
        }

        // 3. Print bottom row (right to left)
        // Start from cols - 2 because bottom-right corner is already printed
        for (int colIdx = cols - 2; colIdx >= 0; colIdx--) {
            System.out.print(matrix[rows - 1][colIdx] + " ");
        }

        // 4. Print left column (bottom to top)
        // Start from rows - 2 because bottom-left corner is already printed
        // Stop at row 1 because top-left corner is already printed
        for (int rowIdx = rows - 2; rowIdx >= 1; rowIdx--) {
            System.out.print(matrix[rowIdx][0] + " ");
        }
    }
}
