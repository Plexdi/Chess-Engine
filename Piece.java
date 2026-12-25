public enum Piece {
    wP, wR, wN, wB, wQ, wK,
    bP, bR, bN, bB, bQ, bK,
    E;

    public boolean isWhite() {
        return this == wP || this == wR || this == wN || this == wB || this == wQ || this == wK;
    }

    public boolean isBlack(){
        return this == bP || this == bR || this == bN || this == bB || this == bQ || this == bK;
    }
}