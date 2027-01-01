import java.util.ArrayList;

/*
 * The chess board and the current state of the game.
 * Sets up the starting position, prints the board and plays moves.
 * move() only plays a move if the piece can make it, and undoes it if it leaves your own king in check.
 * Also keeps the history of moves played by each side (used for castling).
 */
public class Board {
    // board[row][col], row 0 is white's back row and row 7 is black's
    Piece[][] board = new Piece[8][8];
    MoveGenerator moveGenerator;
    ArrayList<Move> white_history = new ArrayList<>(); 
    ArrayList<Move> black_history = new ArrayList<>(); 


    // void setupBoard(){
    //     for (int r = 0; r < 8; r++){
    //         for (int c = 0; c < 8; c++){
    //             board[r][c] = Piece.E;
    //         }
    //     }
    // }

    void setupBoard(){
        // pawns 
        // white pawns
        for (int c = 0; c < 8; c++){
            board[1][c] = Piece.wP;
        }   
        // black pawns     
        for (int c = 0; c < 8; c++){
            board[6][c] = Piece.bP;
        }
        //WHITE PIECES
        board[0][0] = Piece.wR;
        board[0][1] = Piece.wN;
        board[0][2] = Piece.wB;
        board[0][3] = Piece.wQ;
        board[0][4] = Piece.wK;
        board[0][5] = Piece.wB;
        board[0][6] = Piece.wN;
        board[0][7] = Piece.wR;

        //BLACK PIECES
        board[7][0] = Piece.bR; 
        board[7][1] = Piece.bN;
        board[7][2] = Piece.bB;
        board[7][3] = Piece.bQ;
        board[7][4] = Piece.bK;
        board[7][5] = Piece.bB;
        board[7][6] = Piece.bN;
        board[7][7] = Piece.bR;

        for (int r = 2; r < 6; r++){
            for (int c = 0; c < 8; c++){
                board[r][c] = Piece.E;
            }
        }
    }

    void printBoard(){
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public Board(){
        setupBoard();
        this.moveGenerator = new MoveGenerator(this);

    }

    // plays a move, but only if it is one of the moves that piece can make
    void move(Piece piece, int start_row, int start_col, int end_row, int end_col, boolean isWhite){
        ArrayList<Move> moves = new ArrayList<>();
        Piece boardPiece = board[start_row][start_col];
        int kingRow = 0; 
        int kingCol = 0; 
        Piece capturPiece = board[end_row][end_col];
        boolean moved = false; //true only if the move was really played
        boolean promotion = false; 
        
        
        if(isWhite == true){
            if(piece == Piece.wP){
                moves.addAll(moveGenerator.generatePawnMoves(start_row, start_col));
            }
            if(piece == Piece.wR){
                moves.addAll(moveGenerator.generateRookMoves(start_row, start_col));
            }
            if(piece == Piece.wK){
                moves.addAll(moveGenerator.generateKingMoves(start_row, start_col));
                moves.addAll(moveGenerator.generateCastlingMoves(start_row, start_col));
            }
            if(piece == Piece.wB){
                moves.addAll(moveGenerator.generateBishopMoves(start_row, start_col));
            }
            if(piece == Piece.wQ){
                moves.addAll(moveGenerator.generateQueenMoves(start_row, start_col));
            }
            if(piece == Piece.wN){
                moves.addAll(moveGenerator.generateKnightMoves(start_row, start_col));
            }
        } else{
            if(piece == Piece.bP){
                moves.addAll(moveGenerator.generatePawnMoves(start_row, start_col));
            }
            if(piece == Piece.bR){
                moves.addAll(moveGenerator.generateRookMoves(start_row, start_col));
            }
            if(piece == Piece.bK){
                moves.addAll(moveGenerator.generateKingMoves(start_row, start_col));
                moves.addAll(moveGenerator.generateCastlingMoves(start_row, start_col));
            }
            if(piece == Piece.bB){
                moves.addAll(moveGenerator.generateBishopMoves(start_row, start_col));
            }
            if(piece == Piece.bQ){
                moves.addAll(moveGenerator.generateQueenMoves(start_row, start_col));
            }
            if(piece == Piece.bN){
                moves.addAll(moveGenerator.generateKnightMoves(start_row, start_col));
            }
        }

        //-> store the pieces that has moved and the piece on the square that is intended to move and king current positions 
        // -> make the moves that was requested 
        // look for the requested move in the list, if it is not there the board stays the same
        for (int i = 0; i < moves.size(); i++){
                if(end_col == moves.get(i).end_col && end_row == moves.get(i).end_row ){
                    board[moves.get(i).end_row][moves.get(i).end_col] = boardPiece;
                    if (boardPiece == Piece.wP || boardPiece == Piece.bP){
                        promotion = checkForPromotion(end_row, end_col);
                    }
                    board[start_row][start_col] = Piece.E;
                    moved = true;
                    break;
                } 
            }

        //scans the entire board after a move has been made to find where the king is. 
        for (int j = 0; j < 8; j++){
            for (int k = 0; k < 8; k++){
                if (isWhite == true){
                    if (board[j][k] == Piece.wK){
                        kingRow = j;
                        kingCol = k;
                    }
                } else { 
                    if (board[j][k] == Piece.bK){
                        kingRow = j;
                        kingCol = k;
                    }
                }
            }
        }
        // -> call isKingInCheck method 
        // -> if return true then put the pieces back into its original position 
        if (moveGenerator.isKingInCheck(kingRow, kingCol) == true){
            board[start_row][start_col] = boardPiece;
            board[end_row][end_col] = capturPiece;
            moved = false;
        }
            // -> if return false then do nothing as the board was already updated, and display it  
        
        //castling: the king moved two squares, so the rook jumps to the other side of it
        if (moved && (boardPiece == Piece.wK || boardPiece == Piece.bK)){
            if (end_col - start_col == 2){ //king side
                board[start_row][5] = board[start_row][7];
                board[start_row][7] = Piece.E;
            } if (end_col - start_col == -2){ //queen side
                board[start_row][3] = board[start_row][0];
                board[start_row][0] = Piece.E;
            }
        }

        if (moved && isWhite == true){
            if (promotion == true){
                promotion(end_row, end_col, Piece.wQ);
            }
            white_history.add(new Move(boardPiece, start_row, start_col, end_row, end_col));
        } else if (moved){
            if (promotion == true){
                promotion(end_row, end_col, Piece.bQ);
            }
            black_history.add(new Move(boardPiece, start_row, start_col, end_row, end_col));
        }

    }

    boolean checkForPromotion(int row, int col){
        Boolean promotion = false;
        Piece boardPiece = board[row][col];
        if (boardPiece.isWhite() && row == 7){
            promotion = true; 
        } if (boardPiece.isBlack() && row == 0)
            promotion = true;
        return promotion; 
    }

    void promotion(int row, int col, Piece promotionPiece){
        board[row][col] = promotionPiece;
    }

}