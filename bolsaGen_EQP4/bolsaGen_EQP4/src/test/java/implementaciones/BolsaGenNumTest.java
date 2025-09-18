package implementaciones;

import excepciones.BolsaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BolsaGenNumTest {

    BolsaGenNum<Double> bolsa;

    @BeforeEach
    void setUp() {
        bolsa = new BolsaGenNum<>(5); // bolsa de capacidad 5
    }

    @Test
    void testSuma() {
        bolsa.agrega(2.0);
        bolsa.agrega(3.0);
        bolsa.agrega(5.0);
        assertEquals(10.0, bolsa.suma(), 0.0001);
    }

    @Test
    void testPromedio() {
        bolsa.agrega(2.0);
        bolsa.agrega(4.0);
        bolsa.agrega(6.0);
        assertEquals(4.0, bolsa.promedio(), 0.0001);
    }

    @Test
    void testMayores() {
        bolsa.agrega(2.0);
        bolsa.agrega(4.0);
        bolsa.agrega(6.0);
        // Promedio = 4, mayores que promedio: 6.0 → 1
        assertEquals(1, bolsa.mayores());
    }

    @Test
    void testSumaBolsaVacia() {
        assertThrows(BolsaException.class, () -> bolsa.suma());
    }

    @Test
    void testPromedioBolsaVacia() {
        assertThrows(BolsaException.class, () -> bolsa.promedio());
    }

    @Test
    void testMayoresBolsaVacia() {
        assertThrows(BolsaException.class, () -> bolsa.mayores());
    }
}