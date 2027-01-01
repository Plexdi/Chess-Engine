import java.util.ArrayList;

/*
 * Starts the program.
 * Right now it is a small manual test: a black rook is put in front of the white king,
 * so the pawn move should be undone because the king is in check.
 */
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
