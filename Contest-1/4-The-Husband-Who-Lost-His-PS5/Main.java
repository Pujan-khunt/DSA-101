import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input for rows and cols
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        // Create 2d array with dimension: rows x cols
        char[][] grid = new char[rows][cols];

        // Take input for the 2d array
        // Each cell contains one symbol:
        // '.' -> empty cell
        // 'A' -> alarm
        // 'P' -> PS5
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.next().charAt(0);
            }
        }

        // =========================
        // Logic
        // =========================
        // The husband starts from the bottom-left corner.
        //
        // He traverses the grid column by column in a wave pattern:
        //
        // Column 0 (even) -> bottom to top
        // Column 1 (odd) -> top to bottom
        // Column 2 (even) -> bottom to top
        // Column 3 (odd) -> top to bottom
        //
        // and so on...
        //
        // Example for a 4 x 3 grid:
        //
        // Column 0: (3,0) -> (2,0) -> (1,0) -> (0,0)
        // Column 1: (0,1) -> (1,1) -> (2,1) -> (3,1)
        // Column 2: (3,2) -> (2,2) -> (1,2) -> (0,2)
        //
        // At every visited cell:
        // 1. Print the symbol.
        // 2. If the symbol is 'A', increment alarm count.
        // 3. If the symbol is 'P', print it and stop immediately.
        //
        // We need to print:
        // - All visited symbols in order (space-separated)
        // - Number of alarms triggered before finding the PS5

        int alarmCount = 0;
        boolean foundPS5 = false;

        // Iterate through all columns
        for (int colIdx = 0; colIdx < cols && !foundPS5; colIdx++) {

            // Even column -> bottom to top
            if (isEven(colIdx)) {
                for (int rowIdx = rows - 1; rowIdx >= 0; rowIdx--) {
                    char currentCell = grid[rowIdx][colIdx];

                    // Print the current symbol
                    System.out.print(currentCell + " ");

                    // Count alarms
                    if (currentCell == 'A') {
                        alarmCount++;
                    }

                    // Stop immediately if PS5 is found
                    if (currentCell == 'P') {
                        foundPS5 = true;
                        break;
                    }
                }
            } else {
                // Odd column -> top to bottom
                for (int rowIdx = 0; rowIdx < rows; rowIdx++) {
                    char currentCell = grid[rowIdx][colIdx];

                    // Print the current symbol
                    System.out.print(currentCell + " ");

                    // Count alarms
                    if (currentCell == 'A') {
                        alarmCount++;
                    }

                    // Stop immediately if PS5 is found
                    if (currentCell == 'P') {
                        foundPS5 = true;
                        break;
                    }
                }
            }
        }

        // Move to the next line after printing all visited symbols
        System.out.println();

        // Print the number of alarms triggered before finding the PS5
        System.out.println(alarmCount);
    }

    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        }
        return false;
    }
}
