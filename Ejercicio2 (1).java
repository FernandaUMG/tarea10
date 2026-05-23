class NodoPolinomio {
    int coeficiente;
    int exponente;
    NodoPolinomio siguiente;

    public NodoPolinomio(int c, int e) {
        coeficiente = c;
        exponente = e;
        siguiente = null;
    }
}

class Polinomio {
    NodoPolinomio inicio;

    public void agregarTermino(int c, int e) {

        NodoPolinomio nuevo = new NodoPolinomio(c, e);

        if (inicio == null) {
            inicio = nuevo;
        } else {

            NodoPolinomio aux = inicio;

            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }

            aux.siguiente = nuevo;
        }
    }

    // Mostrar polinomio
    public void mostrar() {

        NodoPolinomio aux = inicio;

        while (aux != null) {

            if (aux.exponente == 0) {
                System.out.print(aux.coeficiente);
            } else {
                System.out.print(aux.coeficiente + "x^" + aux.exponente);
            }

            if (aux.siguiente != null) {
                System.out.print(" + ");
            }

            aux = aux.siguiente;
        }

        System.out.println();
    }

    // Evaluar polinomio
    public double evaluar(double x) {

        double resultado = 0;

        NodoPolinomio aux = inicio;

        while (aux != null) {

            resultado += aux.coeficiente * Math.pow(x, aux.exponente);

            aux = aux.siguiente;
        }

        return resultado;
    }
}

public class Ejercicio2 {

    public static void main(String[] args) {

        Polinomio p = new Polinomio();

        p.agregarTermino(3, 4);
        p.agregarTermino(-4, 2);
        p.agregarTermino(11, 0);

        System.out.println("Polinomio:");
        p.mostrar();

        System.out.println("\nTabla de valores:");

        for (double x = 0; x <= 5; x += 0.5) {

            System.out.println("x = " + x +
                    " -> f(x) = " + p.evaluar(x));
        }
    }
}