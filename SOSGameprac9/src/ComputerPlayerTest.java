import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ComputerPlayerTest {

    private Game game;
    private ComputerPlayer computerPlayer;

    @BeforeEach
    void setUp() {
        game = new Game();  // Assumes Game initializes the board and is ready to play
        computerPlayer = new ComputerPlayer("Computer", game);
    }

    @Test
    void testMakeMove() {
        assertDoesNotThrow(() -> computerPlayer.makeMove(), "Expected makeMove() to execute without throwing an exception.");
    }
}

