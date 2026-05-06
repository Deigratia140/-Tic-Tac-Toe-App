public class TicTacToe {

    // UC9: Check Winning Condition
    public static boolean checkWin(char[] board, char symbol) {

        int[][] winPatterns = {
                {0, 1, 2}, // row 1
                {3, 4, 5}, // row 2
                {6, 7, 8}, // row 3
                {0, 3, 6}, // column 1
                {1, 4, 7}, // column 2
                {2, 5, 8}, // column 3
                {0, 4, 8}, // diagonal
                {2, 4, 6}  // diagonal
        };

        // Loop through patterns
        for (int[] pattern : winPatterns) {

            if (board[pattern[0]] == symbol &&
                    board[pattern[1]] == symbol &&
                    board[pattern[2]] == symbol) {

                return true; // winner found
            }
        }

        return false; // no winner
    }

    // Test main method
    public static void main(String[] args) {

        char[] board = {
                'X', 'X', 'X',
                '-', 'O', '-',
                'O', '-', '-'
        };

        if (checkWin(board, 'X')) {
            System.out.println("Player X wins!");
        } else {
            System.out.println("No winner yet.");
        }
    }
}