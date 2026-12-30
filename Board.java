import java.util.ArrayList;

public class Board {
    // board[row][col], row 0 is white's back row and row 7 is black's
    Piece[][] board = new Piece[8][8];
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
    }

    // plays a move, but only if it is one of the moves that piece can make
    void move(Piece piece, int start_row, int start_col, int end_row, int end_col, boolean isWhite){
        ArrayList<Move> moves = new ArrayList<>();
        Piece boardPiece = board[start_row][start_col];
        int kingRow = 0; 
        int kingCol = 0; 
        Piece capturPiece = board[end_row][end_col];
        boolean moved = false; //true only if the move was really played
        
        if(isWhite == true){
            if(piece == Piece.wP){
                moves.addAll(generatePawnMoves(start_row, start_col));
            }
            if(piece == Piece.wR){
                moves.addAll(generateRookMoves(start_row, start_col));
            }
            if(piece == Piece.wK){
                moves.addAll(generateKingMoves(start_row, start_col));
                moves.addAll(generateCastlingMoves(start_row, start_col));
            }
            if(piece == Piece.wB){
                moves.addAll(generateBishopMoves(start_row, start_col));
            }
            if(piece == Piece.wQ){
                moves.addAll(generateQueenMoves(start_row, start_col));
            }
            if(piece == Piece.wN){
                moves.addAll(generateKnightMoves(start_row, start_col));
            }
        } else{
            if(piece == Piece.bP){
                moves.addAll(generatePawnMoves(start_row, start_col));
            }
            if(piece == Piece.bR){
                moves.addAll(generateRookMoves(start_row, start_col));
            }
            if(piece == Piece.bK){
                moves.addAll(generateKingMoves(start_row, start_col));
                moves.addAll(generateCastlingMoves(start_row, start_col));
            }
            if(piece == Piece.bB){
                moves.addAll(generateBishopMoves(start_row, start_col));
            }
            if(piece == Piece.bQ){
                moves.addAll(generateQueenMoves(start_row, start_col));
            }
            if(piece == Piece.bN){
                moves.addAll(generateKnightMoves(start_row, start_col));
            }
        }

        //-> store the pieces that has moved and the piece on the square that is intended to move and king current positions 
        // -> make the moves that was requested 
        // look for the requested move in the list, if it is not there the board stays the same
        for (int i = 0; i < moves.size(); i++){
                if(end_col == moves.get(i).end_col && end_row == moves.get(i).end_row ){
                    board[moves.get(i).end_row][moves.get(i).end_col] = boardPiece;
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
        if (isKingInCheck(kingRow, kingCol) == true){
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
            white_history.add(new Move(boardPiece, start_row, start_col, end_row, end_col));
        } else if (moved){
            black_history.add(new Move(boardPiece, start_row, start_col, end_row, end_col));
        }

    }
    
    ArrayList<Move> generateKnightMoves(int row, int col){ //method that generate knights moves
        Piece boardPiece = board[row][col]; //the starting position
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
                Piece target = board[newRow][newCol];
                if (target == Piece.E || target.isWhite() != boardPiece.isWhite()){moves.add(new Move(boardPiece, row, col, newRow, newCol));}
                
            }
            
        }
        
        return moves;
    }
    
    ArrayList<Move> generateKingMoves(int row, int col){ //not completed still need to do condition for when king faces off with another king 
        Piece boardPiece = board[row][col]; 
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
                Piece target = board[newRow][newCol];
                if (target == Piece.E || target.isWhite() != boardPiece.isWhite()){moves.add(new Move(boardPiece, row, col, newRow,newCol));}
            }
        }
        
        return moves; 
    }

    // checks if the king is allowed to castle, only called from move()
    // (calling this from generateKingMoves makes isKingInCheck loop forever)
    ArrayList<Move> generateCastlingMoves(int row, int col){
        Piece boardPiece = board[row][col]; 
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
            for(int i = 0; i < white_history.size(); i++){
                if (white_history.get(i).piece == Piece.wK){
                    queen_side_castling = false; 
                    king_side_castling = false; 
                }
            }
        } if (boardPiece.isBlack()){
            for(int i = 0; i < black_history.size(); i++){
                if (black_history.get(i).piece == Piece.bK){
                    queen_side_castling = false; 
                    king_side_castling = false; 
                }
            }
        }
        //2. checks whether the rook has moved or not (check both rooks)
        if (boardPiece.isWhite()){
            for(int i = 0; i < white_history.size(); i++){
                if (white_history.get(i).piece == Piece.wR){
                    int rook_row = white_history.get(i).start_row;
                    int rook_col = white_history.get(i).start_col; 

                    if (rook_row == 0 && rook_col == 0){
                        queen_side_castling = false;
                    }if (rook_row == 0 && rook_col == 7){
                        king_side_castling = false;
                    } 
                }
            }
        } if (boardPiece.isBlack()){
            for(int i = 0; i < black_history.size(); i++){
                if (black_history.get(i).piece == Piece.bR){
                    int rook_row = black_history.get(i).start_row;
                    int rook_col = black_history.get(i).start_col; 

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
            if (board[0][1] != Piece.E || board[0][2] != Piece.E || board[0][3] != Piece.E){
                queen_side_castling = false; 
            } if (board[0][5] != Piece.E || board[0][6] != Piece.E){
                king_side_castling = false; 
            }
        } if (boardPiece.isBlack()){
            if (board[7][1] != Piece.E || board[7][2] != Piece.E || board[7][3] != Piece.E){
                queen_side_castling = false; 
            } if (board[7][5] != Piece.E || board[7][6] != Piece.E){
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
            if (board[pawn_row][c] == enemy_pawn){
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
        } if (board[home_row][0] != rook){
            queen_side_castling = false;
        } if (board[home_row][7] != rook){
            king_side_castling = false;
        }

        if (queen_side_castling){
            moves.add(new Move(boardPiece, row, col, row + special_offset[0][0], col + special_offset[0][1]));
        } if (king_side_castling){
            moves.add(new Move(boardPiece, row, col, row + special_offset[1][0], col + special_offset[1][1]));
        }

        return moves; 
    }

    ArrayList<Move> generateBishopMoves(int row, int col){ //generate bishop
        Piece boardPiece = board[row][col];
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

            // keep sliding in this direction until we hit a piece or the edge of the board
            while (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){ //conditions to check whether if the moves is on the not out of the board
                Piece target = board[newRow][newCol];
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

    // generate rook, slides the same way as the bishop but in straight lines
    ArrayList<Move> generateRookMoves(int row, int col){
        Piece boardPiece = board[row][col]; 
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
                Piece target = board[newRow][newCol];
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

    // generate queen, rook and bishop directions combined
    ArrayList<Move> generateQueenMoves(int row, int col){
        Piece boardPiece = board[row][col];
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
                    Piece target = board[newRow][newCol];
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

    // generate pawn, white moves up the rows and black moves down (no en passant or promotion yet)
    ArrayList<Move> generatePawnMoves(int row, int col){
        int newRow; 
        int newCol;
        Piece boardPiece = board[row][col]; 
        ArrayList<Move> moves = new ArrayList<>(); 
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
            target = board[newRow][newCol];
            if (target == Piece.E){
                moves.add(new Move(boardPiece, row, col, newRow, newCol));
            } 

        }

        // two squares forward, only from the starting row and if both squares are empty
        if (boardPiece.isWhite()){
            if (row == 1){
                newRow = row + offsets_white[3][0];
                if (board[newRow][col] == Piece.E && board[2][col] == Piece.E){
                    moves.add(new Move(boardPiece, row, col, newRow, col));
                }
            }
        }

        if (boardPiece.isBlack()){
            if (row == 6){
                newRow = row - offsets_white[3][0];
                if (board[newRow][col] == Piece.E && board[5][col] == Piece.E){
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
            target = board[newRow][newCol];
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
            target = board[newRow][newCol];
            if(target != Piece.E){
                if (target.isWhite() != boardPiece.isWhite()){
                    moves.add(new Move(boardPiece, row, col, newRow, newCol));
                }
            }
            
        }
        return moves;

    }

    // collects every move for one colour (does not check if the king is left in check yet)
    ArrayList<Move> checkAllLegalMoves(boolean isWhite){
        ArrayList<Move> moves = new ArrayList<>();
        Piece piece; 

        //Check which colour 
        if (isWhite == true){
            for (int i = 0; i < 8; i++){ //loops through the entire board
                for (int j = 0; j < 8; j++){
                    //extract the piece on that square 
                    piece = board[i][j];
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
            for (int i = 0; i < 8; i++){ //loops through the entire board
                for (int j = 0; j < 8; j++){
                    //extract the piece on that square 
                    piece = board[i][j];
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

    boolean isKingInCheck(int row, int col){ //
        boolean check = false;
        ArrayList<Move> moves = new ArrayList<>();


        if (board[row][col].isWhite()){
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
}