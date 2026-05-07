package resol.GonzalezIg;

import java.util.Scanner;

public class Ejercicio3 {

    public static void ejecutar(Scanner sc) {
        System.out.println("\nEjercicio 3 - Buscar caracter");

        System.out.print("Ingrese una cadena de texto: ");
        String texto = sc.nextLine();

        System.out.print("Ingrese un caracter: ");
        char caracter = sc.nextLine().charAt(0);

        mostrarPosicionesYPorcentaje(texto, caracter);
    }

    public static void mostrarPosicionesYPorcentaje(String texto, char caracter) {
        int cantidad = 0;

        char buscado = Character.toLowerCase(caracter);

        System.out.print("Posiciones donde aparece '" + caracter + "': ");

        for (int i = 0; i < texto.length(); i++) {
            if (Character.toLowerCase(texto.charAt(i)) == buscado) {
                System.out.print(i + " ");
                cantidad++;
            }
        }

        double porcentaje = 0;

        if (texto.length() > 0) {
            porcentaje = (cantidad * 100.0) / texto.length();
        }

        System.out.println();
        System.out.println("La letra '" + caracter + "' representa el " + porcentaje + "% del texto.");
    }
}