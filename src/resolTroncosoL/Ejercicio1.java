package resolTroncosoL;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Ejercicio1 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        // Primera fecha
        System.out.println("=== Primera fecha ===");
        System.out.print("Ingrese fecha (yyyy-MM-dd): ");
        LocalDate fecha1 = LocalDate.parse(sc.next());

        System.out.print("Ingrese hora (HH:mm): ");
        LocalTime hora1 = LocalTime.parse(sc.next());

        LocalDateTime f1 = LocalDateTime.of(fecha1, hora1);

        // Segunda fecha
        System.out.println("=== Segunda fecha ===");
        System.out.print("Ingrese fecha (yyyy-MM-dd): ");
        LocalDate fecha2 = LocalDate.parse(sc.next());

        System.out.print("Ingrese hora (HH:mm): ");
        LocalTime hora2 = LocalTime.parse(sc.next());

        LocalDateTime f2 = LocalDateTime.of(fecha2, hora2);

        // Comparación
        if (f1.isAfter(f2)) {
            System.out.println("La primera fecha es mayor");
        } else if (f1.isBefore(f2)) {
            System.out.println("La segunda fecha es mayor");
        } else {
            System.out.println("Ambas fechas son iguales");
        }
    }
}
