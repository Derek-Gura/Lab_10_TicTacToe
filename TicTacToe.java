import java.util.Scanner;

public class TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        boolean playAgain;

        do {
            clearBoard();
            display();

            String currentPlayer = "X";
            boolean gameOver = false;

            while (!gameOver) {
                // Get player move
                int row = SafeInput.getRangedInt(console, currentPlayer + " - Enter row", 0, ROWS - 1);
                int col = SafeInput.getRangedInt(console, currentPlayer + " - Enter col", 0, COLS - 1);

                if (isValidMove(row, col)) {
                    board[row][col] = currentPlayer;
                    display();

                    if (isWin(currentPlayer)) {
                        System.out.println(currentPlayer + " wins!");
                        gameOver = true;
                    } else if (isTie()) {
                        System.out.println("It's a tie!");
                        gameOver = true;
                    } else {
                        currentPlayer = currentPlayer.equals("X") ? "O" : "X"; // Switch player
                    }
                } else {
                    System.out.println("Invalid move, try again.");
                }
            }

            playAgain = SafeInput.getYNConfirm(console, "Play again?");
        } while (playAgain);

        console.close();
    }

    // ---------------- Helper Methods ----------------

    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++)
                board[r][c] = " ";
    }

    private static void display() {
        System.out.println();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + board[r][c]);
                if (c < COLS - 1) System.out.print(" |");
            }
            System.out.println();
            if (r < ROWS - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) && board[r][1].equals(player) && board[r][2].equals(player))
                return true;
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) && board[1][c].equals(player) && board[2][c].equals(player))
                return true;
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        return (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) ||
                (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player));
    }

    private static boolean isTie() {
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++)
                if (board[r][c].equals(" "))
                    return false;
        return true;
    }
}