import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
/*
 * JUnit tests for Board.
 * Checks that pieces are on the right squares when a new game is set up.
 */
public class BoardTest {
    
    @Test 
    void testWhiteKingStartingPosition(){
        //arrange - act - assert 
        Board board = new Board();
        assertEquals(Piece.wK, board.board[0][4]);
    }

    @Test 
    void testBlackRookPosition(){
        Board board = new Board();
        assertEquals(Piece.bR, board.board[7][0]);
    }

    @Test
    void checkKingCastlingRightsOnStartingPosition(){
        Board board = new Board(); 
        MoveGenerator moveGenerator = new MoveGenerator(board);
        ArrayList<Move> moves = moveGenerator.generateCastlingMoves(0,4);
        assertEquals(0, moves.size());
         
    }

    @Test 
    void checkingKingCastlingRightsKingSide(){
        Board board = new Board(); 
        board.board[7][5] = Piece.E;
        board.board[7][6] = Piece.E; 
        MoveGenerator moveGenerator = new MoveGenerator(board);
        ArrayList<Move> moves = moveGenerator.generateCastlingMoves(7,4);
        assertEquals(1, moves.size());
    }
    
    @Test 
    void WhitePawnPromotion(){
        Board board = new Board();
        Piece piece = Piece.wP;
        board.board[6][2] = Piece.wP;
        board.board[7][2] = Piece.E;
        board.move(piece, 6, 2, 7, 2, true);
        assertEquals(Piece.wQ, board.board[7][2]);
    }

}
