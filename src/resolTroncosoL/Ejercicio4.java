package resolTroncosoL;

import java.time.LocalDate;
import java.util.Scanner;

public class Ejercicio4 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese fecha nacimiento (yyyy-MM-dd): ");
        LocalDate fecha = LocalDate.parse(sc.next());

        System.out.println("Naciste un: " + fecha.getDayOfWeek());
    }
}
