package TicTacToe;
import java.util.stream.IntStream;

public class Board {
    private char[][] board;

    public Board() {
        board = new char[3][3];
        initializeBoard();
    }

    public void initializeBoard() {
        IntStream.range(0, 3).forEach(i ->
                IntStream.range(0, 3).forEach(j -> board[i][j] = ' ')
        );
    }

    public void printBoard() {
        System.out.println("Tic Tac Toe Board with Positions");
        System.out.println("-------------------------");

        IntStream.range(0, 3).forEach(i -> {System.out.print("| ");
            IntStream.range(0, 3).forEach(j -> System.out.print("("+ i + "," + j + ") | "));
            System.out.println();
            System.out.println("-------------------------");
        });

    }

    public boolean move(int row, int col, char symbol) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }

    public boolean checkWinner(char symbol) {
        return IntStream.range(0, 3).anyMatch(i ->
                (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) || // row
                        (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)    // col
        ) || (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)      // diagonal
                || (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol);
    }

    public boolean isFull() {
        return IntStream.range(0, 3)
                .boxed()
                .flatMap(i -> IntStream.range(0, 3).mapToObj(j -> board[i][j]))
                .noneMatch(c -> c == ' ');
    }
}
