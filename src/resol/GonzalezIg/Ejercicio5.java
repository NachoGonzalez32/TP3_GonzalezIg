package resol.GonzalezIg;

import java.util.Scanner;

public class Ejercicio5 {

    public static void ejecutar(Scanner sc) {
        System.out.println("\nEjercicio 5 - Decimal a binario");

        System.out.print("Ingrese un numero entero positivo: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("Debe ingresar un numero positivo.");
        } else {
            String binario = convertirABinario(numero);
            System.out.println("El numero en binario es: " + binario);
        }
    }

    public static String convertirABinario(int decimal) {
        if (decimal == 0) {
            return "0";
        }

        String binario = "";

        while (decimal > 0) {
            int resto = decimal % 2;
            binario = resto + binario;
            decimal = decimal / 2;
        }

        return binario;
    }
}