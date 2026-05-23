import java.util.Random;

class Nodo {
    int dato;
    Nodo siguiente;

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

class ListaEnlazada {
    Nodo inicio;

    // Insertar al final
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            Nodo aux = inicio;

            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }

            aux.siguiente = nuevo;
        }
    }

    // Mostrar lista
    public void mostrar() {
        Nodo aux = inicio;

        while (aux != null) {
            System.out.print(aux.dato + " -> ");
            aux = aux.siguiente;
        }

        System.out.println("null");
    }

    // Eliminar nodos mayores a un valor
    public void eliminarMayores(int valor) {

        // Eliminar desde el inicio
        while (inicio != null && inicio.dato > valor) {
            inicio = inicio.siguiente;
        }

        Nodo actual = inicio;

        while (actual != null && actual.siguiente != null) {

            if (actual.siguiente.dato > valor) {
                actual.siguiente = actual.siguiente.siguiente;
            } else {
                actual = actual.siguiente;
            }
        }
    }
}

public class Ejercicio1 {
    public static void main(String[] args) {

        ListaEnlazada lista = new ListaEnlazada();
        Random r = new Random();

        // Crear 10 números aleatorios positivos
        for (int i = 0; i < 10; i++) {
            int num = r.nextInt(100) + 1;
            lista.insertarFinal(num);
        }

        System.out.println("Lista original:");
        lista.mostrar();

        int valor = 50;

        lista.eliminarMayores(valor);

        System.out.println("\nLista eliminando mayores a " + valor + ":");
        lista.mostrar();
    }
}