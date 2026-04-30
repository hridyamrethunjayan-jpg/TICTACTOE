package org.example;

public class TicTacToe {
    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    static char computerSymbol = 'O';

    public static void main(String[] args) {
        ComputerMove.computerMove();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public class ComputerMove {
        static void computerMovw() {
            Random random = new Random();

            while (True) {
                int slot = random.nextInt(9) + 1;
                int row = (slot - 1) / 3;
                int col = (slot - 1) % 3;

                if (TicTacToe.board[row][col] == '-') {
                    TicTactoe.board[row][col] = TicTacToe.computerSymbol;
                    break;
                }
            }
        }
    }
}