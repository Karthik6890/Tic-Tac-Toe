import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[5][5];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter Player 1 name (X): ");
        String player1 = sc.nextLine();
        System.out.print("Enter Player 2 name (O): ");
        String player2 = sc.nextLine();
        char currentSymbol = 'X';
        String currentPlayer = player1;

        initBoard();

        System.out.println("Game started between " + player1 + " and " + player2);

        while (true) {
            printBoard();

            System.out.println(currentPlayer + "'s turn to play");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if (!isValidMove(row, col)) {
                System.out.println("Invalid move. Try again.");
                continue;
            }

            board[row][col] = currentSymbol;

            if (checkWinner(currentSymbol)) {
                printBoard();
                System.out.println(currentPlayer + " wins!");
                break;
            }

            if (isBoardFull()) {
                printBoard();
                System.out.println("Game Draw!");
                break;
            }

            // Switch player
            if (currentSymbol == 'X') {
                currentSymbol = 'O';
                currentPlayer = player2;
            } else {
                currentSymbol = 'X';
                currentPlayer = player1;
            }
        }
    }

    // Initialize board
    static void initBoard() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Print board exactly like screenshot
    static void printBoard() {
        System.out.println("\nCurrent Board:");

        System.out.print("    ");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + "   ");
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.print("  +");
            for (int j = 0; j < 5; j++) {
                System.out.print("---+");
            }
            System.out.println();

            System.out.print(i + " |");
            for (int j = 0; j < 5; j++) {
                System.out.print(" " + board[i][j] + " |");
            }
            System.out.println();
        }

        System.out.print("  +");
        for (int j = 0; j < 5; j++) {
            System.out.print("---+");
        }
        System.out.println();
    }

    // Validate move
    static boolean isValidMove(int r, int c) {
        return r >= 0 && r < 5 && c >= 0 && c < 5 && board[r][c] == ' ';
    }

    // Check winner (row, column, diagonals)
    static boolean checkWinner(char s) {

        // Rows
        for (int i = 0; i < 5; i++) {
            boolean win = true;
            for (int j = 0; j < 5; j++) {
                if (board[i][j] != s) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Columns
        for (int j = 0; j < 5; j++) {
            boolean win = true;
            for (int i = 0; i < 5; i++) {
                if (board[i][j] != s) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Main diagonal
        boolean win = true;
        for (int i = 0; i < 5; i++) {
            if (board[i][i] != s) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Anti-diagonal
        win = true;
        for (int i = 0; i < 5; i++) {
            if (board[i][4 - i] != s) {
                win = false;
                break;
            }
        }
        return win;
    }

    // Check draw
    static boolean isBoardFull() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
