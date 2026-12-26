
import java.util.*;

public class TicTacToe {

    static String[] board;
    static String turn;

    // Method to check the winner
    static String checkwinner() {

        for (int a = 0; a < 8; a++) {

            String line = null;

            switch (a) {
                case 0:
                    line = board[0] + board[1] + board[2];
                    break;
                case 1:
                    line = board[3] + board[4] + board[5];
                    break;
                case 2:
                    line = board[6] + board[7] + board[8];
                    break;
                case 3:
                    line = board[0] + board[3] + board[6];
                    break;
                case 4:
                    line = board[1] + board[4] + board[7];
                    break;
                case 5:
                    line = board[2] + board[5] + board[8];
                    break;
                case 6:
                    line = board[0] + board[4] + board[8];
                    break;
                case 7:
                    line = board[2] + board[4] + board[6];
                    break;
            }

            if (line.equals("XXX")) {
                return "X";
            } else if (line.equals("OOO")) {
                return "O";
            }
        }

        for (int a = 0; a < 9; a++) {

            if (Arrays.asList(board).contains(String.valueOf(a + 1))) {
                return null;
            }
        }

        return "draw";
    }

    static void printboard() {

        System.out.println("|---|---|---|");
        System.out.println("| " + board[0] + " | " + board[1] + " | " + board[2] + " |");
        System.out.println("|-----------|");
        System.out.println("| " + board[3] + " | " + board[4] + " | " + board[5] + " |");
        System.out.println("|-----------|");
        System.out.println("| " + board[6] + " | " + board[7] + " | " + board[8] + " |");
        System.out.println("|---|---|---|");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        board = new String[9];
        turn = "X";

        String winner = null;

        for (int i = 0; i < 9; i++) {
            board[i] = String.valueOf(i + 1);
        }

        System.out.println("Welcome to Tic-Tac-Toe!");
        printboard();

        while (winner == null) {

            System.out.println(turn + ", enter a slot number (1-9):");

            try {

                int num = sc.nextInt();
                if (num < 1 || num > 9) {
                    System.out.println("Invalid choice! Please enter a number between 1 and 9.");
                    continue;
                }

                if (board[num - 1].equals(String.valueOf(num))) {
                    board[num - 1] = turn;
                    printboard();

                    winner = checkwinner();

                    if (winner == null) {
                        turn = turn.equals("X") ? "O" : "X";
                    }

                } else {

                    System.out.println("Slot already taken! Please select another slot.");
                }

            } catch (InputMismatchException e) {

                System.out.println("Invalid input! Please enter a valid number.");
                sc.next();
            }
        }

        if (winner.equalsIgnoreCase("draw")) {

            System.out.println("It's a draw! Thanks for playing.");
        } else {
            System.out.println("Congratulations! " + winner + " has won! Thanks for playing.");
        }
        sc.close();
    }
}
