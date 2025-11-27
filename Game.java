package TicTacToe;
import java.util.Scanner;

public class Game {
    private final Board board;
    private final Player p1;   // keep both players stored
    private final Player p2;
    private Player currentPlayer;

    public Game(Player p1, Player p2) {
        this.board = new Board();
        this.p1 = p1;
        this.p2 = p2;
        this.currentPlayer = p1; // start with p1
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        System.out.println("🎮 Tic Tac Toe Game Started!");
        board.printBoard();

        while (true) {
            System.out.print(currentPlayer.getName() + " (" + currentPlayer.getSymbol() + "), enter row and col (0-2): ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if (board.move(row, col, currentPlayer.getSymbol())) {
                board.printBoard();

                if (board.checkWinner(currentPlayer.getSymbol())) {
                    System.out.println("Congratulations, " + currentPlayer.getName() + " wins!");
                    break; // game ends
                } else if (board.isFull()) {
                    System.out.println("It's a draw!");
                    break; // game ends
                }

                // Switch players
                currentPlayer = (currentPlayer == p1) ? p2 : p1;
            } else {
                System.out.println("Invalid move, try again!");
            }
        }

        //  After game ends, ask for replay
        System.out.print("Play again? (Y/N): ");
        char again = sc.next().toUpperCase().charAt(0);

        if (again == 'Y') {
            board.initializeBoard(); // clear board
            currentPlayer = p1; // reset to first player
            play(); // restart game
        } else {
            System.out.println("Thanks for playing Tic Tac Toe!");
        }
    }
}

