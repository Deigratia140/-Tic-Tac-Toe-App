public class PlaceMove {

    // Method to place a move on the board
    public static boolean placeMove(char[] board, int position, char symbol) {

        // Check if position is valid (1–9)
        if (position < 1 || position > 9) {
            System.out.println("Invalid position!");
            return false;
        }

        // Convert position to index (0–8)
        int index = position - 1;

        // Check if cell is already occupied
        if (board[index] == 'X' || board[index] == 'O') {
            System.out.println("Cell already occupied!");
            return false;
        }

        // Place symbol
        board[index] = symbol;

        return true;
    }

    // Method to display board
    public static void printBoard(char[] board) {
        System.out.println("\nBoard:");
        for (int i = 0; i < 9; i++) {
            System.out.print(board[i] + " ");
            if ((i + 1) % 3 == 0) {
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {

        // Initial board (empty positions 1–9)
        char[] board = {'1','2','3','4','5','6','7','8','9'};

        printBoard(board);

        // Example moves
        placeMove(board, 5, 'X'); // center
        placeMove(board, 1, 'O'); // top-left
        placeMove(board, 5, 'O'); // invalid (already occupied)

        printBoard(board);
    }
}

    public static void main(String[] args) {

        // Initial board (empty positions 1–9)
        char[] board = {'1','2','3','4','5','6','7','8','9'};

        printBoard(board);

        // Example moves
        placeMove(board, 5, 'X'); // center
        placeMove(board, 1, 'O'); // top-left
        placeMove(board, 5, 'O'); // invalid (already occupied)

        printBoard(board);
    }
}