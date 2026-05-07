package resol.GonzalezIg;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Ejercicio4 {

    public static void ejecutar(Scanner sc) {
        System.out.println("\nEjercicio 4 - Dias entre fechas");

        System.out.print("Ingrese la primera fecha AAAA-MM-DD: ");
        LocalDate fecha1 = LocalDate.parse(sc.nextLine());

        System.out.print("Ingrese la segunda fecha AAAA-MM-DD: ");
        LocalDate fecha2 = LocalDate.parse(sc.nextLine());

        if (fecha1.isBefore(fecha2)) {
            long dias = calcularDiasEntreFechas(fecha1, fecha2);
            System.out.println("Cantidad de dias entre ambas fechas: " + dias);
        } else {
            System.out.println("Error: la primera fecha debe ser anterior a la segunda.");
        }
    }

    public static long calcularDiasEntreFechas(LocalDate fecha1, LocalDate fecha2) {
        return ChronoUnit.DAYS.between(fecha1, fecha2);
    }
}