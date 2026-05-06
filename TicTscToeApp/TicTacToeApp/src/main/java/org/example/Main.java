import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // UC6: Place Move
    public static boolean placeMove(char[] board, int position, char symbol) {
        if (position < 0 || position >= board.length) return false;
        if (board[position] == 'X' || board[position] == 'O') return false;

        board[position] = symbol;
        return true;
    }

    // UC7: Computer Move
    public static void computerMove(char[] board) {
        Random random = new Random();

        while (true) {
            int position = random.nextInt(9); // 0–8
            if (placeMove(board, position, 'O')) {
                System.out.println("Computer placed O at position " + (position + 1));
                break;
            }
        }
    }

    // Print Board
    public static void printBoard(char[] board) {
        for (int i = 0; i < board.length; i++) {
            System.out.print(board[i] == '\0' ? "-" : board[i]);

            if ((i + 1) % 3 == 0)
                System.out.println();
            else
                System.out.print(" | ");
        }
    }

    // Check Winner
    public static boolean checkWin(char[] b, char s) {
        int[][] winPositions = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for (int[] pos : winPositions) {
            if (b[pos[0]] == s && b[pos[1]] == s && b[pos[2]] == s)
                return true;
        }
        return false;
    }

    // Check Draw
    public static boolean checkDraw(char[] board) {
        for (char c : board) {
            if (c != 'X' && c != 'O')
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char[] board = new char[9];

        boolean gameOver = false;

        while (!gameOver) {

            // PLAYER TURN
            printBoard(board);
            System.out.print("Enter position (1-9): ");
            int pos = sc.nextInt() - 1;

            if (!placeMove(board, pos, 'X')) {
                System.out.println("Invalid move! Try again.");
                continue;
            }

            // Check win
            if (checkWin(board, 'X')) {
                printBoard(board);
                System.out.println("Player wins!");
                gameOver = true;
                break;
            }

            // Check draw
            if (checkDraw(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                break;
            }

            // COMPUTER TURN
            computerMove(board);

            // Check win
            if (checkWin(board, 'O')) {
                printBoard(board);
                System.out.println("Computer wins!");
                gameOver = true;
                break;
            }

            // Check draw
            if (checkDraw(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                break;
            }
        }

        sc.close();
    }
}