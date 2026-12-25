import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        board.board[1][4] = Piece.bR;     // black rook directly in front of king
        board.printBoard();
        System.out.println("---");
        board.move(Piece.wP, 1, 3, 2, 3, true);  // try moving a different pawn
        board.printBoard();
    }
}
