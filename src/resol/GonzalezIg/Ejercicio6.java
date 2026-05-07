package resol.GonzalezIg;

import java.util.Scanner;

public class Ejercicio6 {

    public static void ejecutar(Scanner sc) {
        System.out.println("\nEjercicio 6 - Cifrado Cesar");

        System.out.print("Ingrese un mensaje: ");
        String mensaje = sc.nextLine();

        System.out.print("Ingrese el desplazamiento: ");
        int desplazamiento = sc.nextInt();
        sc.nextLine();

        String cifrado = cifrarCesar(mensaje, desplazamiento);

        System.out.println("Mensaje cifrado: " + cifrado);
    }

    public static String cifrarCesar(String mensaje, int desplazamiento) {
        String resultado = "";

        for (int i = 0; i < mensaje.length(); i++) {
            char c = mensaje.charAt(i);

            if (c >= 'a' && c <= 'z') {
                char nuevo = (char) ((c - 'a' + desplazamiento) % 26 + 'a');
                resultado += nuevo;
            } else if (c >= 'A' && c <= 'Z') {
                char nuevo = (char) ((c - 'A' + desplazamiento) % 26 + 'A');
                resultado += nuevo;
            } else {
                resultado += c;
            }
        }

        return resultado;
    }
}