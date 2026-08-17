package kata;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void greetsTheWorld() {
        assertEquals("Hello, world!", App.greet());
    }
}
