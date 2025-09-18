package implementaciones;

import excepciones.BolsaException;

/**
 * Bolsa genérica de números que permite operaciones básicas.
 * @param <T> Tipo de número que hereda de Number
 */
public class BolsaGenNum<T extends Number> extends BolsaGen<T> {

    public BolsaGenNum(int tamBolsa) {
        super(tamBolsa);
    }

    public double suma() {
        if (obtenNumObjetos() == 0) {
            throw new BolsaException("ERROR: La bolsa está vacía.");
        }
        double suma = 0;
        for (int i = 0; i < obtenerNumObjetos(); i++) {
            suma += ((T[]) obtenObjetos())[i].doubleValue();
        }
        return suma;
    }

    public double promedio() {
        return suma() / obtenerNumObjetos();
    }

    public int mayores() {
        double prom = promedio();
        int contador = 0;
        for (int i = 0; i < obtenerNumObjetos(); i++) {
            if (((T[]) obtenObjetos())[i].doubleValue() > prom) {
                contador++;
            }
        }
        return contador;
    }

    // Método de conveniencia para evitar llamar obtenObjetos() muchas veces
    private int obtenNumObjetos() {
        return obtenerNumObjetos();
    }
}
