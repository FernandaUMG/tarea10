import java.util.Scanner;

public class Ejercicio3 {

    public static boolean esPalindromo(String texto) {

        texto = texto.toLowerCase().replace(" ", "");

        String invertido = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido += texto.charAt(i);
        }

        return texto.equals(invertido);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine();

        if (esPalindromo(frase)) {
            System.out.println("Es palíndromo");
        } else {
            System.out.println("No es palíndromo");
        }
    }
}