import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input for number of rows in pyramid.
        int rows = sc.nextInt();

        // e.g. rows = 5
        // * -> rowIdx = 0 -> 1 star
        // ** -> rowIdx = 1 -> 2 star
        // *** -> rowIdx = 2 -> 3 star
        // **** -> rowIdx = 3 -> 4 star
        // ***** -> rowIdx = 4 -> 5 star

        // Pattern: number of stars in a row = rowIdx + 1

        // Iterating all rows and building pattern row wise.
        for (int rowIdx = 0; rowIdx < rows; rowIdx++) {
            // number of stars in a row = rowIdx + 1;
            for (int i = 0; i < rowIdx + 1; i++) {
                System.out.print("*");
            }
            // Print a empty line to go to new row
            System.out.println();
        }
    }
}
