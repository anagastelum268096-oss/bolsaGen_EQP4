import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PruebaJUnitTest {

    @Test
    void sumaSimple() {
        int resultado = 2 + 3;
        assertEquals(5, resultado);
    }
}