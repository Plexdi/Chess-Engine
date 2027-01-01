/*
 * One move: which piece is moving, the square it starts on and the square it ends on.
 * It only stores the information, Board.move() is what actually plays it.
 */
public class Move {
    int start_row, start_col; 
    int end_row, end_col;
    Piece piece; 

    public Move(Piece piece, int start_row, int start_col, int end_row, int end_col ){
        this.piece = piece;
        this.start_row = start_row;
        this.start_col = start_col;
        this.end_row = end_row;
        this.end_col = end_col;
    }

    public String toString() {
        return "(" + start_row + "," + start_col + ") -> (" + end_row + "," + end_col + ")";
}
}

