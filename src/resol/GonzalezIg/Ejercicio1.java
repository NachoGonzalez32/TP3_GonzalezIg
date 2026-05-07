package resol.GonzalezIg;

import java.util.Scanner;

public class Ejercicio1 {

    public static void ejecutar(Scanner sc) {
        int[] numeros = new int[10];

        System.out.println("\nEjercicio 1 - Numeros primos");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        double promedio = promedioPrimos(numeros);

        System.out.println("El promedio de los numeros primos es: " + promedio);
    }

    public static boolean esPrimo(int n) {
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static double promedioPrimos(int[] numeros) {
        int suma = 0;
        int cantidad = 0;

        for (int num : numeros) {
            if (esPrimo(num)) {
                suma += num;
                cantidad++;
            }
        }

        if (cantidad == 0) {
            return 0;
        }

        return (double) suma / cantidad;
    }
}