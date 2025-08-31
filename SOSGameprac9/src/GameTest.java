import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GameTest {

    @Test
    void testGameInitialization() {
        assertDoesNotThrow(() -> new Game(), "Game initialization should complete without throwing an exception.");
    }
}

