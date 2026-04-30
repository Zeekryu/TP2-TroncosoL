package resolTroncosoL;

import java.time.LocalDate;
import java.util.Scanner;

public class Ejercicio2 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese fecha nacimiento (yyyy-MM-dd): ");
        LocalDate nacimiento = LocalDate.parse(sc.next());

        LocalDate hoy = LocalDate.now();
        int dias = 0;

        LocalDate temp = nacimiento;
        while (temp.isBefore(hoy)) {
            temp = temp.plusDays(1);
            dias++;
        }

        System.out.println("Días vividos: " + dias);
    }
}
