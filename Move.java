public class Move {
    int start_row, start_col; 
    int end_row, end_col;

    public Move(int start_row, int start_col, int end_row, int end_col ){
        this.start_row = start_row;
        this.start_col = start_col;
        this.end_row = end_row;
        this.end_col = end_col;
    }

    public String toString() {
        return "(" + start_row + "," + start_col + ") -> (" + end_row + "," + end_col + ")";
}
}

