import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class MorseLogicTest {

    MorseLogic logic = new MorseLogic();

    @Test
    void testSingleLetterToMorse(){
        assertEquals(".-", logic.toMorse("A"));
    }

    @Test
    void testWordToMorse() {
        assertEquals(".... . .---", logic.toMorse("HEJ"));
    }

    @Test
    void testMorseToEnglish() {
        assertEquals("HEJ", logic.toEnglish(".... . .---"));
    }

    @Test
    void testInvalidCharacterThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> logic.toMorse("A1"));
    }

    @Test
    void testInvalidMorseThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> logic.toEnglish("...---..."));
    }
}
