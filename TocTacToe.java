package TicTacToe;

import java.util.Random;
import java.util.Scanner;

public class TocTacToe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ra = new Random();

        System.out.print("Enter Player 1 name: ");
        String name1 = sc.nextLine();
        System.out.print("Enter Player 2 name: ");
        String name2 = sc.nextLine();

        // Toss
        String tossWinner = ra.nextBoolean() ? name1 : name2;
        System.out.println("Toss winner: " + tossWinner);

        // Symbol choice
        System.out.print(tossWinner + ", choose your symbol (X or O): ");
        char chosen = sc.next().toUpperCase().charAt(0);
        while (chosen != 'X' && chosen != 'O') {
            System.out.print("Invalid! Choose X or O: ");
            chosen = sc.next().toUpperCase().charAt(0);
        }
        Player p1, p2;
        if (tossWinner.equals(name1)) {
            p1 = new Player(name1, chosen);
            p2 = new Player(name2, (chosen == 'X') ? 'O' : 'X');
        } else {
            p1 = new Player(name2, chosen);
            p2 = new Player(name1, (chosen == 'X') ? 'O' : 'X');
        }

        new Game(p1, p2).play();
        sc.close();
    }
}

