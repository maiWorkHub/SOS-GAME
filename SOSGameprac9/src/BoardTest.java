import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        Game game = new Game();
        board = new Board(5, game); // Example with a 5x5 board
    }

    @Test
    void testBoardIsEmptyOnInitialization() {
        for (int i = 0; i < board.getBoardSize(); i++) {
            for (int j = 0; j < board.getBoardSize(); j++) {
                assertEquals("", board.getBoardLabels()[i][j].getText(), 
                    "Expected cell at (" + i + ", " + j + ") to be empty on initialization.");
            }
        }
    }
}

