package resolTroncosoL;

import java.time.*;
import java.util.Scanner;

public class Ejercicio6 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fecha nacimiento (yyyy-MM-dd): ");
        LocalDate nacimiento = LocalDate.parse(sc.next());

        LocalDate hoy = LocalDate.now();
        LocalDate cumple = nacimiento.withYear(hoy.getYear());

        if (cumple.isBefore(hoy)) {
            cumple = cumple.plusYears(1);
        }

        long dias = hoy.until(cumple).getDays();

        // mejor cálculo total:
        long diasTotal = java.time.temporal.ChronoUnit.DAYS.between(hoy, cumple);

        System.out.println("Faltan " + diasTotal + " días para tu cumpleaños");
    }
}
