import java.util.Scanner;

/**
 * Programa principal para utilizar el monticulo minimo.
 */
public class Main {

    public static void menu() {
        Scanner teclado = new Scanner(System.in);
        MinHeap monticulo = new MinHeap();
        int opcion;

        do {
            System.out.println("\n===== MENU MONTICULO MINIMO =====");
            System.out.println("1. Insertar un elemento");
            System.out.println("2. Eliminar el minimo");
            System.out.println("3. Consultar el minimo (peek)");
            System.out.println("4. Crear monticulo con heapify");
            System.out.println("5. Mostrar monticulo");
            System.out.println("6. Mostrar cantidad de elementos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            while (!teclado.hasNextInt()) {
                System.out.print("Ingrese una opcion valida: ");
                teclado.next();
            }

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Digite el valor que desea insertar: ");

                    if (teclado.hasNextInt()) {
                        int valor = teclado.nextInt();
                        monticulo.insertar(valor);

                        System.out.println("Elemento insertado correctamente.");
                    } else {
                        System.out.println("Debe ingresar un numero entero.");
                        teclado.next();
                    }
                    break;

                case 2:
                    if (monticulo.estaVacio()) {
                        System.out.println("El monticulo esta vacio.");
                    } else {
                        int eliminado = monticulo.eliminarMin();

                        System.out.println("Elemento minimo eliminado: "
                                + eliminado);
                    }
                    break;

                case 3:
                    if (monticulo.estaVacio()) {
                        System.out.println("El monticulo esta vacio.");
                    } else {
                        System.out.println("El menor elemento es: "
                                + monticulo.peek());
                    }
                    break;

                case 4:
                    System.out.print("Cuantos elementos desea ingresar?: ");

                    if (!teclado.hasNextInt()) {
                        System.out.println("Debe ingresar una cantidad valida.");
                        teclado.next();
                        break;
                    }

                    int cantidad = teclado.nextInt();

                    if (cantidad < 0) {
                        System.out.println("La cantidad no puede ser negativa.");
                        break;
                    }

                    int[] arreglo = new int[cantidad];

                    for (int i = 0; i < cantidad; i++) {
                        System.out.print("Digite el elemento "
                                + (i + 1) + ": ");

                        while (!teclado.hasNextInt()) {
                            System.out.print("Ingrese un numero entero: ");
                            teclado.next();
                        }

                        arreglo[i] = teclado.nextInt();
                    }

                    monticulo.heapify(arreglo);

                    System.out.println("Monticulo creado correctamente.");
                    break;

                case 5:
                    monticulo.mostrar();
                    break;

                case 6:
                    System.out.println("Cantidad de elementos: "
                            + monticulo.tamanio());
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    public static void main(String[] args) {
        menu();
    }
}