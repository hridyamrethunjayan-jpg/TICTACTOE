package org.example;
public class TicTacToe{
    public static char[] board=new char[3][3];
}
class PlaceMove{
    public static void execute(int row, int col, char symbol){
        TicTacToe.board[row][col]=symbol;
    }
}
class Main{
    public static void main(String[] args){
        PlaceMove.execute(0,0,'X');
        System.out.println(TicTacToe.board[0][0]);
    }
}