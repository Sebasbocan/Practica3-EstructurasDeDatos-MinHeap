import java.util.ArrayList;

/**
 * Implementacion de un monticulo minimo utilizando ArrayList.
 * El elemento menor siempre se encuentra en la posicion 0.
 */
public class MinHeap {

    private ArrayList<Integer> monticulo;

    // Constructor
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // Verifica si el monticulo esta vacio.
    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    // Inserta un elemento y aplica upHeapify.
    public void insertar(int nodo) {
        monticulo.add(nodo);
        upHeapify(monticulo.size() - 1);
    }

    // Sube recursivamente un elemento si es menor que su padre.
    private void upHeapify(int i) {
        if (i <= 0) {
            return;
        }

        int padre = (i - 1) / 2;

        if (monticulo.get(i) < monticulo.get(padre)) {
            intercambiar(i, padre);
            upHeapify(padre);
        }
    }

    // Elimina y retorna el elemento minimo.
    public int eliminarMin() {
        if (estaVacio()) {
            System.out.println("El monticulo esta vacio.");
            return -1;
        }

        int minimo = monticulo.get(0);
        int ultimo = monticulo.remove(monticulo.size() - 1);

        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }

        return minimo;
    }

    // Baja recursivamente un elemento para restaurar el orden.
    private void downHeapify(int i) {
        int izquierdo = 2 * i + 1;
        int derecho = 2 * i + 2;
        int menor = i;

        if (izquierdo < monticulo.size()
                && monticulo.get(izquierdo) < monticulo.get(menor)) {
            menor = izquierdo;
        }

        if (derecho < monticulo.size()
                && monticulo.get(derecho) < monticulo.get(menor)) {
            menor = derecho;
        }

        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    // Consulta el elemento minimo sin eliminarlo.
    public int peek() {
        if (estaVacio()) {
            System.out.println("El monticulo esta vacio.");
            return -1;
        }

        return monticulo.get(0);
    }

    // Convierte un arreglo en un monticulo minimo.
    public void heapify(int[] arreglo) {
        monticulo.clear();

        if (arreglo == null) {
            return;
        }

        for (int valor : arreglo) {
            monticulo.add(valor);
        }

        for (int i = monticulo.size() / 2 - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    // Intercambia dos elementos del monticulo.
    private void intercambiar(int i, int j) {
        int temporal = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temporal);
    }

    // Retorna la cantidad de elementos.
    public int tamanio() {
        return monticulo.size();
    }

    // Muestra el contenido del monticulo.
    public void mostrar() {
        System.out.println("Monticulo: " + monticulo);
    }
}