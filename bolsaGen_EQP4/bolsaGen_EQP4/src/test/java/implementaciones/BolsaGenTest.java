package implementaciones;

import excepciones.BolsaException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BolsaGenTest {

    // ---------------- Constructor ----------------
    @Test
    void constructorConTamanoNegativoDebeLanzarExcepcion() {
        assertThrows(BolsaException.class, () -> new BolsaGen<String>(-1));
    }

    @Test
    void constructorConTamanoValidoInicializaCorrectamente() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        assertEquals(0, bolsa.obtenerNumObjetos(), "Debe iniciar con 0 objetos");
        assertTrue(bolsa.vacia(), "La bolsa debe iniciar vacia");
    }

    // ---------------- Agregar ----------------
    @Test
    void agregaIncrementaNumObjetosYContieneElemento() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        assertEquals(1, bolsa.obtenerNumObjetos());
        assertTrue(bolsa.contiene("A"));
    }

    @Test
    void agregaMasDelTamañoMaximoLanzaExcepcion() {
        BolsaGen<String> bolsa = new BolsaGen<>(1);
        bolsa.agrega("X");
        assertThrows(BolsaException.class, () -> bolsa.agrega("Y"));
    }

    // ---------------- Remover ----------------
    @Test
    void remueveAleatorioLanzaExcepcionSiVacia() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        assertThrows(BolsaException.class, bolsa::remueve);
    }

    @Test
    void remueveAleatorioEliminaElemento() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        bolsa.agrega("B");
        String eliminado = bolsa.remueve();
        assertNotNull(eliminado);
        assertEquals(1, bolsa.obtenerNumObjetos());
    }

    @Test
    void remueveElementoEspecificoEliminaCorrectamente() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("A");
        bolsa.agrega("B");
        String eliminado = bolsa.remueve("A");
        assertEquals("A", eliminado);
        assertFalse(bolsa.contiene("A"));
        assertEquals(1, bolsa.obtenerNumObjetos());
    }

    @Test
    void remueveElementoInexistenteRetornaNull() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agrega("A");
        assertNull(bolsa.remueve("X"));
    }

    // ---------------- Limpieza ----------------
    @Test
    void limpiaDejaBolsaVacia() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agrega("A");
        bolsa.agrega("B");
        bolsa.limpia();
        assertTrue(bolsa.vacia());
        assertEquals(0, bolsa.obtenerNumObjetos());
    }

    // ---------------- Cuenta ----------------
    @Test
    void cuentaDevuelveNumeroCorrectoDeElementos() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("X");
        bolsa.agrega("X");
        bolsa.agrega("Y");
        assertEquals(2, bolsa.cuenta("X"));
        assertEquals(1, bolsa.cuenta("Y"));
        assertEquals(0, bolsa.cuenta("Z"));
    }

    // ---------------- Contiene ----------------
    @Test
    void contieneDetectaElementoCorrectamente() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agrega("A");
        assertTrue(bolsa.contiene("A"));
        assertFalse(bolsa.contiene("B"));
    }

    // ---------------- ObtenObjetos ----------------
    @Test
    void obtenObjetosDevuelveArregloCorrecto() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agrega("Uno");
        bolsa.agrega("Dos");
        Object[] esperado = {"Uno", "Dos"};
        assertArrayEquals(esperado, bolsa.obtenObjetos());
    }

    // ---------------- toString ----------------
    @Test
    void toStringGeneraRepresentacionCorrecta() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agrega("A");
        bolsa.agrega("B");
        String esperado = "Bolsa [A, B]";
        assertEquals(esperado, bolsa.toString());
    }
}