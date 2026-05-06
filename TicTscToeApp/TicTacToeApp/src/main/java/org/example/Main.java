import java.util.Random;

public class TicTacToe {

    // UC6: Place Move
    public static boolean placeMove(char[] board, int position, char symbol) {

        if (position < 0 || position >= board.length) {
            return false;
        }

        if (board[position] == 'X' || board[position] == 'O') {
            return false;
        }

        board[position] = symbol;
        return true;
    }

    // UC7: Computer Random Move
    public static void computerMove(char[] board) {

        Random random = new Random();
        int position;

        while (true) {

            // Generate random number 1–9
            int slot = random.nextInt(9) + 1;

            // Convert to index (0–8)
            position = slot - 1;

            // Try placing move
            if (placeMove(board, position, 'O')) {
                System.out.println("Computer placed 'O' at position: " + slot);
                break;
            }
        }
    }

    // Display Board
    public static void printBoard(char[] board) {
        for (int i = 0; i < board.length; i++) {

            System.out.print(board[i] == '\0' ? "-" : board[i]);

            if ((i + 1) % 3 == 0) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
    }

    public static void main(String[] args) {

        char[] board = new char[9];

        // Example moves
        placeMove(board, 0, 'X');
        placeMove(board, 4, 'X');

        // Computer move
        computerMove(board);

        // Show board
        printBoard(board);
    }
}