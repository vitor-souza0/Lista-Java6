import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CompletoTest {

    @Test
    void somaDoisInteiros() {
        assertEquals(13, completo.soma(8, 5));
    }

    @Test
    void somaComZero() {
        assertEquals(7, completo.soma(7, 0));
    }
}
