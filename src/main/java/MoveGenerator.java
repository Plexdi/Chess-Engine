import java.util.ArrayList;

/*
 * Works out which moves the pieces on a Board can make.
 * There is one generate...Moves() method for each piece, plus one for castling.
 * Also has isKingInCheck() and checkAllLegalMoves(), which lists every move for one side.
 * checkAllLegalMoves() does not include castling or check if a move leaves the king in check, Board.move() handles that.
 */
public class MoveGenerator {
    Board board; 
    
    public MoveGenerator(Board board){
        this.board = board; 
    }

    ArrayList<Move> generateKnightMoves(int row, int col){ 
        Piece boardPiece = this.board.board[row][col]; //the starting position
        ArrayList<Move> moves = new ArrayList<>();
        
        int[][] offsets_white = { //listing available moves for the knights 
            {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
            {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
        };
        int[][] offsets_black = { //listing available moves for the knights 
            {-2, -1}, {-2, 1}, {2, -1}, {2, 1},
            {-1, -2}, {-1, 2}, {1, -2}, {1, 2}
        };

        // pick the offsets for the side that is moving (black is white's flipped)
        int[][] offsets;
        if (boardPiece.isWhite()){
            offsets = offsets_white;
        } else {
            offsets = offsets_black;
        }
        
        
        
        for(int i = 0; i < 8; i++){ //looping through the offset
            int newRow = row + offsets[i][0];
            int newCol = col + offsets[i][1];
            
            if (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
                Piece target = this.board.board[newRow][newCol];
                if (target == Piece.E || target.isWhite() != boardPiece.isWhite()){moves.add(new Move(boardPiece, row, col, newRow, newCol));}
                
            }
            
        }
        
        return moves;
    }
    
    ArrayList<Move> generateBishopMoves(int row, int col){ 
        Piece boardPiece = this.board.board[row][col];
        ArrayList<Move> moves = new ArrayList<>();

        int[][] offsets_white = {
            {1, 1},
            {-1,-1},
            {1, -1},
            {-1, 1}
        };
        int[][] offsets_black = {
            {-1, -1},
            {1,1},
            {-1, 1},
            {1, -1}
        };

        int[][] offsets;
        if (boardPiece.isWhite()){
            offsets = offsets_white;
        } else {
            offsets = offsets_black;
        }

        for (int i = 0; i < offsets.length; i++){//loop through the offset 
            int newRow = row + offsets[i][0];
            int newCol = col + offsets[i][1];

            // keep sliding in this direction until we hit a piece or the edge of the this.board.board
            while (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){ //conditions to check whether if the moves is on the not out of the this.board.board
                Piece target = this.board.board[newRow][newCol];
                if (target == Piece.E){
                    moves.add(new Move(boardPiece, row, col, newRow, newCol));
                    newRow += offsets[i][0];
                    newCol += offsets[i][1];
                } else if (target.isWhite() != boardPiece.isWhite()){
                    moves.add(new Move(boardPiece, row, col, newRow, newCol));
                    break;
                } 
                else{
                    break;
                }
                
            }
            
        }
            
        return moves;
    }

    ArrayList<Move> generateKingMoves(int row, int col){ 
        Piece boardPiece = this.board.board[row][col]; 
        ArrayList<Move> moves = new ArrayList<>();
        
        int[][] offsets_white = {
            {1,0},
            {1,1},
            {0,1},
            {-1,1},
            {-1,0},
            {-1,-1},
            {0,-1},
            {1,-1}
        };
        int[][] offsets_black = {

            {-1,0},
            {-1,-1},
            {0,-1},
            {1,-1},
            {1,0},
            {1,1},
            {0,1},
            {-1,1},
        };
        
        int[][] offsets;
        if (boardPiece.isWhite()){
            offsets = offsets_white;
        } else {
            offsets = offsets_black;
        }

        for(int j = 0; j < 8; j++){ //looping through the offset
            int newRow = row + offsets[j][0];
            int newCol = col + offsets[j][1];
            
            if (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
                Piece target = this.board.board[newRow][newCol];
                if (target == Piece.E || target.isWhite() != boardPiece.isWhite()){moves.add(new Move(boardPiece, row, col, newRow,newCol));}
            }
        }
        
        return moves; 
    }

    ArrayList<Move> generateCastlingMoves(int row, int col){
        Piece boardPiece = this.board.board[row][col]; 
        ArrayList<Move> moves = new ArrayList<>();
        ArrayList<Move> temp = new ArrayList<>(); 
        boolean queen_side_castling = true; 
        boolean king_side_castling = true; 

        int[][] special_offset = { 
            {0, -2}, //queen side castle 
            {0, 2}, //short castle
        };

        //check for castling rights 
        //1. checks whether the king has moved or not (if king has move disable castling rights for both queen and king side)
        if (boardPiece.isWhite()){
            for(int i = 0; i < board.white_history.size(); i++){
                if (board.white_history.get(i).piece == Piece.wK){
                    queen_side_castling = false; 
                    king_side_castling = false; 
                }
            }
        } if (boardPiece.isBlack()){
            for(int i = 0; i < board.black_history.size(); i++){
                if (board.black_history.get(i).piece == Piece.bK){
                    queen_side_castling = false; 
                    king_side_castling = false; 
                }
            }
        }
        //2. checks whether the rook has moved or not (check both rooks)
        if (boardPiece.isWhite()){
            for(int i = 0; i < board.white_history.size(); i++){
                if (board.white_history.get(i).piece == Piece.wR){
                    int rook_row = board.white_history.get(i).start_row;
                    int rook_col = board.white_history.get(i).start_col; 

                    if (rook_row == 0 && rook_col == 0){
                        queen_side_castling = false;
                    }if (rook_row == 0 && rook_col == 7){
                        king_side_castling = false;
                    } 
                }
            }
        } if (boardPiece.isBlack()){
            for(int i = 0; i < board.black_history.size(); i++){
                if (board.black_history.get(i).piece == Piece.bR){
                    int rook_row = board.black_history.get(i).start_row;
                    int rook_col = board.black_history.get(i).start_col; 

                    if (rook_row == 7 && rook_col == 0){
                        queen_side_castling = false;
                    }if (rook_row == 7 && rook_col == 7){
                        king_side_castling = false;
                    }
                }
            }
        }
        //3. check whether there are pieces in between the caslting squares 
        if (boardPiece.isWhite()){
            if (this.board.board[0][1] != Piece.E || this.board.board[0][2] != Piece.E || this.board.board[0][3] != Piece.E){
                queen_side_castling = false; 
            } if (this.board.board[0][5] != Piece.E || this.board.board[0][6] != Piece.E){
                king_side_castling = false; 
            }
        } if (boardPiece.isBlack()){
            if (this.board.board[7][1] != Piece.E || this.board.board[7][2] != Piece.E || this.board.board[7][3] != Piece.E){
                queen_side_castling = false; 
            } if (this.board.board[7][5] != Piece.E || this.board.board[7][6] != Piece.E){
                king_side_castling = false; 
            }
        }
        //4. checks whether you are castling into an attack 
        if (isKingInCheck(row, col) == false){
                temp.addAll(checkAllLegalMoves(boardPiece.isWhite() ? false : true));
                for (int x = 0; x < temp.size(); x++){
                    //a pawn moving straight forward does not attack that square
                    if ((temp.get(x).piece == Piece.wP || temp.get(x).piece == Piece.bP) && temp.get(x).start_col == temp.get(x).end_col){
                        continue;
                    }
                    if (boardPiece.isBlack()){
                        if (temp.get(x).end_row == 7 && temp.get(x).end_col == 2 ||
                            temp.get(x).end_row == 7 && temp.get(x).end_col == 3){
                            queen_side_castling = false;
                         } if (temp.get(x).end_row == 7 && temp.get(x).end_col == 5 || 
                                temp.get(x).end_row == 7 && temp.get(x).end_col == 6 ){
                            king_side_castling = false;
                         }
                    } if (boardPiece.isWhite()){
                        if (temp.get(x).end_row == 0 && temp.get(x).end_col == 2 ||
                            temp.get(x).end_row == 0 && temp.get(x).end_col == 3){
                            queen_side_castling = false;
                         } if (temp.get(x).end_row == 0 && temp.get(x).end_col == 5 || 
                            temp.get(x).end_row == 0 && temp.get(x).end_col == 6 ){
                            king_side_castling = false;
                         }
                    }
            }
        } else {
            king_side_castling = false; 
            queen_side_castling = false;
        }

        //pawns only generate diagonal moves when there is something to capture, so check the enemy pawns next to the back row here
        int pawn_row = boardPiece.isWhite() ? 1 : 6;
        Piece enemy_pawn = boardPiece.isWhite() ? Piece.bP : Piece.wP;
        for (int c = 1; c <= 7; c++){
            if (this.board.board[pawn_row][c] == enemy_pawn){
                if (c <= 4){
                    queen_side_castling = false;
                } if (c >= 4){
                    king_side_castling = false;
                }
            }
        }

        //5. checks that the king and rooks are still on their starting squares (a rook could have been captured)
        int home_row = boardPiece.isWhite() ? 0 : 7;
        Piece rook = boardPiece.isWhite() ? Piece.wR : Piece.bR;
        if (row != home_row || col != 4){
            queen_side_castling = false;
            king_side_castling = false;
        } if (this.board.board[home_row][0] != rook){
            queen_side_castling = false;
        } if (this.board.board[home_row][7] != rook){
            king_side_castling = false;
        }

        if (queen_side_castling){
            moves.add(new Move(boardPiece, row, col, row + special_offset[0][0], col + special_offset[0][1]));
        } if (king_side_castling){
            moves.add(new Move(boardPiece, row, col, row + special_offset[1][0], col + special_offset[1][1]));
        }

        return moves; 
    }

    ArrayList<Move> generateRookMoves(int row, int col){
        Piece boardPiece = this.board.board[row][col]; 
        ArrayList<Move> moves = new ArrayList<>();

        int[][] offsets_white = { 
            {1,0},
            {-1,0},
            {0,1},
            {0,-1}
        };
        int[][] offsets_black = { 
            {-1,0},
            {1,0},
            {0,-1},
            {0,1}
        };

        int[][] offsets;
        if (boardPiece.isWhite()){
            offsets = offsets_white;
        } else {
            offsets = offsets_black;
        }

        for (int i = 0; i < offsets.length; i++){
            int newRow = row + offsets[i][0];
            int newCol = col + offsets[i][1];

            while (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
                Piece target = this.board.board[newRow][newCol];
                if (target == Piece.E){
                    moves.add(new Move(boardPiece, row, col, newRow, newCol));
                    newRow += offsets[i][0];
                    newCol += offsets[i][1];
                } else if (target.isWhite() != boardPiece.isWhite()){
                    moves.add(new Move(boardPiece, row, col, newRow, newCol));
                    break; 
                } else{ 
                    break; 
                }

            }
        }
        return moves; 

    }

    ArrayList<Move> generateQueenMoves(int row, int col){
        Piece boardPiece = this.board.board[row][col];
        ArrayList<Move> moves = new ArrayList<>();
        int[][] offsets_white = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1},   // rook directions
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}   // bishop directions
        };
        int[][] offsets_black = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1},   // rook directions
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1}   // bishop directions
        };

        int[][] offsets;
        if (boardPiece.isWhite()){
            offsets = offsets_white;
        } else {
            offsets = offsets_black;
        }

        for (int i = 0; i < offsets.length; i++){
            int newRow = row + offsets[i][0];
            int newCol = col + offsets[i][1];

            while (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
                    Piece target = this.board.board[newRow][newCol];
                    if (target == Piece.E){
                        moves.add(new Move(boardPiece, row, col, newRow, newCol));
                        newRow += offsets[i][0];
                        newCol += offsets[i][1];
                    } else if (target.isWhite() != boardPiece.isWhite()){
                        moves.add(new Move(boardPiece, row, col, newRow, newCol));
                        break; 
                    } else{ 
                        break; 
                    }

                }
            }
        return moves; 
    }

    ArrayList<Move> generatePawnMoves(int row, int col){
        int newRow; 
        int newCol;
        Piece boardPiece = this.board.board[row][col]; 
        ArrayList<Move> moves = new ArrayList<>(); 
        boolean enPassant = false; 
        int[][] offsets_white = { 
            {1,0},
            {1,1},
            {1,-1},
            {2,0}
        };
        int[][] offsets_black = { 
            {-1,0},
            {-1,-1},
            {-1,1},
            {-2,0}
        };

        if (boardPiece.isWhite()){
            newRow = row + offsets_white[0][0];
            newCol = col + offsets_white[0][1];

        } else {
            newRow = row + offsets_black[0][0];
            newCol = col + offsets_black[0][1];
        }
        
        Piece target;
        
        //check if the square in front is empty 
        if(newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
            target = this.board.board[newRow][newCol];
            if (target == Piece.E){
                moves.add(new Move(boardPiece, row, col, newRow, newCol));
            } 

        }

        // two squares forward, only from the starting row and if both squares are empty
        if (boardPiece.isWhite()){
            if (row == 1){
                newRow = row + offsets_white[3][0];
                if (this.board.board[newRow][col] == Piece.E && this.board.board[2][col] == Piece.E){
                    moves.add(new Move(boardPiece, row, col, newRow, col));
                }
            }
        }

        if (boardPiece.isBlack()){
            if (row == 6){
                newRow = row - offsets_white[3][0];
                if (this.board.board[newRow][col] == Piece.E && this.board.board[5][col] == Piece.E){
                moves.add(new Move(boardPiece, row, col, newRow, col));
                }
            }
        }

        //checks for diagonal 
        if (boardPiece.isWhite()){
            newRow = row + offsets_white[1][0];
            newCol = col + offsets_white[1][1];

        } else {
            newRow = row + offsets_black[1][0];
            newCol = col + offsets_black[1][1];
        }


        if (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
            target = this.board.board[newRow][newCol];
            if (target != Piece.E){
                if (target.isWhite() != boardPiece.isWhite()){
                    moves.add(new Move(boardPiece, row, col, newRow, newCol));
                }
            }
        }

        //checks for diagonal 
        if (boardPiece.isWhite()){
            newRow = row + offsets_white[2][0];
            newCol = col + offsets_white[2][1];

        } else {
            newRow = row + offsets_black[2][0];
            newCol = col + offsets_black[2][1];
        }


        if(newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
            target = this.board.board[newRow][newCol];
            if(target != Piece.E){
                if (target.isWhite() != boardPiece.isWhite()){
                    moves.add(new Move(boardPiece, row, col, newRow, newCol));
                }
            }
            
        }

        //en passant 
        if (boardPiece.isWhite()){
            if(Piece.bP == board.black_history.get(board.black_history.size() - 1).piece){
                int start_row = board.black_history.get(board.black_history.size() - 1).start_row; 
                int end_row = board.black_history.get(board.black_history.size() - 1).end_row;
                int end_col = board.black_history.get(board.black_history.size() - 1).end_col;

                if (end_row - start_row == 2){
                    if (board.board[end_row][end_col+1] == boardPiece || board.board[end_row][end_col-1] == boardPiece){

                        
                    }
                }

                
            }
        }

        return moves;

    }

    boolean isKingInCheck(int row, int col){ //
        boolean check = false;
        ArrayList<Move> moves = new ArrayList<>();


        if (this.board.board[row][col].isWhite()){
            moves.addAll(checkAllLegalMoves(false));
        } else {
            moves.addAll(checkAllLegalMoves(true));
        }

        for (int i = 0; i < moves.size(); i++){
            if (row == moves.get(i).end_row && col == moves.get(i).end_col){
                System.out.println(moves.get(i));
                check = true;
                break;
            }
        } 
        
        return check;
    }

    ArrayList<Move> checkAllLegalMoves(boolean isWhite){
        ArrayList<Move> moves = new ArrayList<>();
        Piece piece; 

        //Check which colour 
        if (isWhite == true){
            for (int i = 0; i < 8; i++){ //loops through the entire board
                for (int j = 0; j < 8; j++){
                    //extract the piece on that square 
                    piece = this.board.board[i][j];
                    if (piece.isWhite() ){ //confirm the piece colour
                        // System.out.println(piece);
                        if (piece == Piece.wR){
                            moves.addAll(generateRookMoves(i, j));
                        }
                        if (piece == Piece.wN){
                            moves.addAll(generateKnightMoves(i, j));
                       }
                        if (piece == Piece.wB){
                            moves.addAll(generateBishopMoves(i, j));
                        }
                        if (piece == Piece.wQ){
                            moves.addAll(generateQueenMoves(i, j));
                        }
                        if (piece == Piece.wK){
                            moves.addAll(generateKingMoves(i, j));
                        }
                        if (piece == Piece.wP){
                            moves.addAll(generatePawnMoves(i, j));
                        }
                    }
                }
            }
        }
        if (isWhite == false){
            for (int i = 0; i < 8; i++){ //loops through the entire this.board.board
                for (int j = 0; j < 8; j++){
                    //extract the piece on that square 
                    piece = this.board.board[i][j];
                    if (piece.isBlack() ){ //confirm the piece colour
                        // System.out.println(piece);
                        if (piece == Piece.bR){
                            moves.addAll(generateRookMoves(i, j));
                        }
                        if (piece == Piece.bN){
                            moves.addAll(generateKnightMoves(i, j));
                       }
                        if (piece == Piece.bB){
                            moves.addAll(generateBishopMoves(i, j));
                        }
                        if (piece == Piece.bQ){
                            moves.addAll(generateQueenMoves(i, j));
                        }
                        if (piece == Piece.bK){
                            moves.addAll(generateKingMoves(i, j));
                        }
                        if (piece == Piece.bP){
                            moves.addAll(generatePawnMoves(i, j));
                        }
                    }
                }
            }
        }

        return moves;
    }

}
