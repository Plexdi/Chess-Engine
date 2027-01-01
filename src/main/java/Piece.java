/*
 * Every kind of piece that can be on a square.
 * First letter is the colour (w = white, b = black), second is the piece
 * (P = pawn, R = rook, N = knight, B = bishop, Q = queen, K = king). E is an empty square.
 */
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