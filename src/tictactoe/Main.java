package tictactoe;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        char[][] board = new char[3][3];
        resetBoard(board);

        char currentPlayer = 'X';
        boolean gameOver = false;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Tic-Tac-Toe (Konsole)");
        System.out.println("Gib Zahlen 1–3 ein. Mit 'q' beenden.\n");

        while (!gameOver) {
            printBoard(board);

            Integer row = readCoord(scanner, "Spieler " + currentPlayer + " → Zeile (1-3): ");
            if (row == null) { System.out.println("Spiel beendet."); break; }

            Integer col = readCoord(scanner, "Spieler " + currentPlayer + " → Spalte (1-3): ");
            if (col == null) { System.out.println("Spiel beendet."); break; }

            int r = row - 1;
            int c = col - 1;

            if (board[r][c] != ' ') {
                System.out.println("Feld belegt. Nochmal!\n");
                continue;
            }

            board[r][c] = currentPlayer;

            if (haveWon(board, currentPlayer)) {
                printBoard(board);
                System.out.println("Spieler " + currentPlayer + " hat gewonnen!");
                gameOver = true;
            } else if (isDraw(board)) {
                printBoard(board);
                System.out.println("Unentschieden!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        scanner.close();
    }

    private static Integer readCoord(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if (s.equalsIgnoreCase("q")) return null;

            s = s.replaceAll("[,.;:]", "");
            try {
                int v = Integer.parseInt(s);
                if (v >= 1 && v <= 3) return v;
            } catch (NumberFormatException ignored) {}
            System.out.println("Ungültig. Bitte eine Zahl von 1 bis 3 eingeben oder 'q'.");
        }
    }

    private static void resetBoard(char[][] board) {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c] = ' ';
    }

    private static boolean haveWon(char[][] board, char p) {
        for (int i = 0; i < 3; i++)
            if ((board[i][0] == p && board[i][1] == p && board[i][2] == p) ||
                (board[0][i] == p && board[1][i] == p && board[2][i] == p))
                return true;
        return (board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
               (board[0][2] == p && board[1][1] == p && board[2][0] == p);
    }

    private static boolean isDraw(char[][] board) {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == ' ') return false;
        return true;
    }

    private static void printBoard(char[][] board) {
        System.out.println("\n    1   2   3");
        System.out.println("  ┌───┬───┬───┐");
        for (int r = 0; r < 3; r++) {
            System.out.print((r + 1) + " │ ");
            for (int c = 0; c < 3; c++) {
                System.out.print(board[r][c] == ' ' ? ' ' : board[r][c]);
                if (c < 2) System.out.print(" │ ");
            }
            System.out.println(" │");
            if (r < 2) System.out.println("  ├───┼───┼───┤");
        }
        System.out.println("  └───┴───┴───┘\n");
    }
}
