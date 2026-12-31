import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
        assertEquals(Piece.wR, board.board[0][0]);
    }

}
