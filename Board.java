import java.util.ArrayList;

public class Board {
    // board[row][col], row 0 is white's back row and row 7 is black's
    Piece[][] board = new Piece[8][8];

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
        
        if(isWhite == true){
            if(piece == Piece.wP){
                moves.addAll(moveGenPawn(start_row, start_col, isWhite));
            }
            if(piece == Piece.wR){
                moves.addAll(moveGenRook(start_row, start_col, isWhite));
            }
            if(piece == Piece.wK){
                moves.addAll(moveGenKing(start_row, start_col, isWhite));
            }
            if(piece == Piece.wB){
                moves.addAll(moveGenBishop(start_row, start_col, isWhite));
            }
            if(piece == Piece.wQ){
                moves.addAll(moveGenQueen(start_row, start_col, isWhite));
            }
            if(piece == Piece.wN){
                moves.addAll(moveGenKnight(start_row, start_col, isWhite));
            }
        } else{
            if(piece == Piece.bP){
                moves.addAll(moveGenPawn(start_row, start_col, isWhite));
            }
            if(piece == Piece.bR){
                moves.addAll(moveGenRook(start_row, start_col, isWhite));
            }
            if(piece == Piece.bK){
                moves.addAll(moveGenKing(start_row, start_col, isWhite));
            }
            if(piece == Piece.bB){
                moves.addAll(moveGenBishop(start_row, start_col, isWhite));
            }
            if(piece == Piece.bQ){
                moves.addAll(moveGenQueen(start_row, start_col, isWhite));
            }
            if(piece == Piece.bN){
                moves.addAll(moveGenKnight(start_row, start_col, isWhite));
            }
        }

        //-> store the pieces that has moved and the piece on the square that is intended to move and king current positions 

        // -> make the moves that was requested 
        // look for the requested move in the list, if it is not there the board stays the same
        for (int i = 0; i < moves.size(); i++){
                if(end_col == moves.get(i).end_col && end_row == moves.get(i).end_row ){
                    board[moves.get(i).end_row][moves.get(i).end_col] = boardPiece;
                    board[start_row][start_col] = Piece.E;
                    break;
                } 
                
            }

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
        // -> call kingSafety method 
        // -> if return true then put the pieces back into its original position 
        if (kingSafety(kingRow, kingCol, isWhite) == true){
            board[start_row][start_col] = boardPiece;
            board[end_row][end_col] = capturPiece;
        }
            // -> if return false then do nothing as the board was already updated, and display it  
    }
    
    
    ArrayList<Move> moveGenKnight(int row, int col, boolean isWhite){ //method that generate knights moves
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
        if (isWhite == true){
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
    
    ArrayList<Move> moveGenKing(int row, int col, boolean isWhite){ //not completed still need to do castling and condition for when king faces off with another king 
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
            {-1,1}
        };

        int[][] offsets;
        if (isWhite == true){
            offsets = offsets_white;
        } else {
            offsets = offsets_black;
        }
        
        for(int i = 0; i < 8; i++){ //looping through the offset
            int newRow = row + offsets[i][0];
            int newCol = col + offsets[i][1];
            
            if (newRow >= 0 && newRow <= 7 && newCol >= 0 && newCol <= 7){
                Piece target = board[newRow][newCol];
                if (target == Piece.E || target.isWhite() != boardPiece.isWhite()){moves.add(new Move(boardPiece, row, col, newRow,newCol));}
            }
        }
        
        return moves; 
    }
    ArrayList<Move> moveGenBishop(int row, int col, boolean isWhite){ //generate bishop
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
        if (isWhite == true){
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
    ArrayList<Move> moveGenRook(int row, int col, boolean isWhite){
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
        if (isWhite == true){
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
    ArrayList<Move> moveGenQueen(int row, int col, boolean isWhite){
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
        if (isWhite == true){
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
    ArrayList<Move> moveGenPawn(int row, int col, boolean isWhite){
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

        if (isWhite == true){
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
        if (isWhite == true){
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
        if (isWhite == true){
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
                            moves.addAll(moveGenRook(i, j, isWhite));
                        }
                        if (piece == Piece.wN){
                            moves.addAll(moveGenKnight(i, j, isWhite));
                       }
                        if (piece == Piece.wB){
                            moves.addAll(moveGenBishop(i, j, isWhite));
                        }
                        if (piece == Piece.wQ){
                            moves.addAll(moveGenQueen(i, j, isWhite));
                        }
                        if (piece == Piece.wK){
                            moves.addAll(moveGenKing(i, j, isWhite));
                        }
                        if (piece == Piece.wP){
                            moves.addAll(moveGenPawn(i, j, isWhite));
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
                            moves.addAll(moveGenRook(i, j, isWhite));
                        }
                        if (piece == Piece.bN){
                            moves.addAll(moveGenKnight(i, j, isWhite));
                       }
                        if (piece == Piece.bB){
                            moves.addAll(moveGenBishop(i, j, isWhite));
                        }
                        if (piece == Piece.bQ){
                            moves.addAll(moveGenQueen(i, j, isWhite));
                        }
                        if (piece == Piece.bK){
                            moves.addAll(moveGenKing(i, j, isWhite));
                        }
                        if (piece == Piece.bP){
                            moves.addAll(moveGenPawn(i, j, isWhite));
                        }
                    }
                }
            }
        }

        return moves;
    }

    boolean kingSafety(int row, int col, boolean isWhite){ //
        boolean check = false;
        ArrayList<Move> moves = new ArrayList<>();


        if (isWhite == true){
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