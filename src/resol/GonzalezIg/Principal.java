package resol.GonzalezIg;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== TRABAJO PRACTICO 3 =====");
            System.out.println("1. Ejercicio 1");
            System.out.println("2. Ejercicio 2");
            System.out.println("3. Ejercicio 3");
            System.out.println("4. Ejercicio 4");
            System.out.println("5. Ejercicio 5");
            System.out.println("6. Ejercicio 6");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Ejercicio1.ejecutar(sc);
                    break;
                case 2:
                    Ejercicio2.ejecutar(sc);
                    break;
                case 3:
                    Ejercicio3.ejecutar(sc);
                    break;
                case 4:
                    Ejercicio4.ejecutar(sc);
                    break;
                case 5:
                    Ejercicio5.ejecutar(sc);
                    break;
                case 6:
                    Ejercicio6.ejecutar(sc);
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);

        sc.close();
    }
}