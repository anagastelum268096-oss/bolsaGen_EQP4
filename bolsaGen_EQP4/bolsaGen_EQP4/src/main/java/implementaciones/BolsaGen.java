package implementaciones;

import excepciones.BolsaException;
import java.util.Random;

public class BolsaGen<T> {
    
    private int tamañoBolsa;         
    private int numObjetos;       
    private T[] bolsa; 

    // Constructor
    public BolsaGen(int tamBolsa) {
        if (tamBolsa <= 0) {
            throw new BolsaException("ERROR: La capacidad debe ser mayor a 0.");
        }
        
        this.tamañoBolsa = tamBolsa;
        this.numObjetos = 0;
        this.bolsa = (T[]) new Object[tamBolsa]; // arreglo genérico
    }

    // Retorna el número de objetos actuales
    public int obtenerNumObjetos(){
        return numObjetos;
    }

    // Comprueba si la bolsa está vacía
    public boolean vacia() {
        return numObjetos == 0;
    }

    // Agrega un objeto genérico
    public void agrega(T objeto){
        if (numObjetos >= tamañoBolsa) {
            throw new BolsaException("ERROR: La bolsa esta llena.");
        }
        bolsa[numObjetos++] = objeto;
    }

    // Remueve un objeto aleatorio
    public T remueve() {
        if (vacia()) {
            throw new BolsaException("ERROR: No se puede eliminar un objeto porque la bolsa esta vacia.");
        }
        Random random = new Random();
        int indice = random.nextInt(numObjetos);
        T objetoRemovido = bolsa[indice];

        for (int i = indice; i < numObjetos - 1; i++) {
            bolsa[i] = bolsa[i + 1];
        }
        numObjetos--;
        return objetoRemovido;
    }

    // Remueve un objeto específico
    public T remueve(T objeto){
        if (vacia()) {
            throw new BolsaException("La bolsa esta vacia y no se puede remover ningun objeto.");
        }
        for (int i = 0; i < numObjetos; i++) {
            if (bolsa[i].equals(objeto)) {
                for (int j = i; j < numObjetos - 1; j++) {
                    bolsa[j] = bolsa[j + 1];
                }
                numObjetos--;
                return objeto;
            }
        }
        return null;
    }

    // Limpia la bolsa
    public void limpia() {
        for (int i = 0; i < numObjetos; i++) {
            bolsa[i] = null;
        }
        numObjetos = 0;
    }

    // Cuenta cuántas veces aparece un objeto
    public int cuenta(T objeto) {
        int contador = 0;
        for (int i = 0; i < numObjetos; i++) {
            if (bolsa[i].equals(objeto)) {
                contador++;
            }
        }
        return contador;
    }

    // Comprueba si contiene un objeto
    public boolean contiene(T objeto) {
        for (int i = 0; i < numObjetos; i++) {
            if (bolsa[i].equals(objeto)) {
                return true;
            }
        }
        return false;
    }

    // Retorna los objetos actuales en un arreglo
    public T[] obtenObjetos() {
        T[] objetosActuales = (T[]) new Object[numObjetos];
        System.arraycopy(bolsa, 0, objetosActuales, 0, numObjetos);
        return objetosActuales;
    }

    // Representación en texto
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bolsa [");
        for (int i = 0; i < numObjetos; i++) {
            if (i > 0) sb.append(", ");
            sb.append(bolsa[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}