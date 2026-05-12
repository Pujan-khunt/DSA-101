import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create a 3 x 3 board
        char[][] board = new char[3][3];

        // Take input for the Tic-Tac-Toe board
        // Each cell contains:
        // 'X' -> Player X
        // 'O' -> Player O
        // '.' -> Empty cell
        for (int rowIdx = 0; rowIdx < 3; rowIdx++) {
            String row = sc.next();
            for (int colIdx = 0; colIdx < 3; colIdx++) {
                board[rowIdx][colIdx] = row.charAt(colIdx);
            }
        }

        // =========================
        // Logic
        // =========================
        // In Tic-Tac-Toe, a player wins if they occupy all 3 cells
        // in any one of the following:
        //
        // 1. Any row
        // 2. Any column
        // 3. Main diagonal
        // 4. Secondary diagonal
        //
        // We will:
        // 1. Check if Player X has won.
        // 2. Check if Player O has won.
        // 3. If nobody has won, check whether the board is full.
        // 4. If the board is full -> Draw
        // 5. Otherwise -> Game is still in progress

        // Check if Player X has a winning line
        if (hasWon(board, 'X')) {
            System.out.println("Player X has won!");
            return;
        }

        // Check if Player O has a winning line
        if (hasWon(board, 'O')) {
            System.out.println("Player O has won!");
            return;
        }

        // Check if there is any empty cell left
        // If none of the players have won, but the board is empty means the game is
        // still pending, otherwise its a draw.
        if (isBoardFull(board)) {
            System.out.println("Draw");
        } else {
            System.out.println("Game is still in progress");
        }
    }

    // Returns true if the given player ('X' or 'O') has any winning line
    public static boolean hasWon(char[][] board, char player) {

        // Check all rows
        for (int rowIdx = 0; rowIdx < 3; rowIdx++) {
            if (board[rowIdx][0] == player && board[rowIdx][1] == player && board[rowIdx][2] == player) {
                return true;
            }
        }

        // Check all columns
        for (int colIdx = 0; colIdx < 3; colIdx++) {
            if (board[0][colIdx] == player && board[1][colIdx] == player && board[2][colIdx] == player) {
                return true;
            }
        }

        // Check main diagonal
        // (0,0), (1,1), (2,2)
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }

        // Check secondary diagonal
        // (0,2), (1,1), (2,0)
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }

        // No winning line found
        return false;
    }

    // Returns true if there are no empty cells ('.') left on the board
    public static boolean isBoardFull(char[][] board) {
        for (int rowIdx = 0; rowIdx < 3; rowIdx++) {
            for (int colIdx = 0; colIdx < 3; colIdx++) {
                if (board[rowIdx][colIdx] == '.') {
                    return false;
                }
            }
        }
        return true;
    }
}
