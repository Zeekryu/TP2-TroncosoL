package resolTroncosoL;

import java.time.*;

public class Ejercicio3 {
    public static void ejecutar() {
        LocalTime inicio = LocalTime.of(7, 0);
        LocalTime fin = LocalTime.of(15, 0);

        long minutos = Duration.between(inicio, fin).toMinutes();

        System.out.println("Duración: " + minutos + " minutos");
    }
}
