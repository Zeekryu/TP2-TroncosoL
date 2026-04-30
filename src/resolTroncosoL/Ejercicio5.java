package resolTroncosoL;

import java.time.*;

public class Ejercicio5 {
    public static void ejecutar() {
        LocalDateTime examen = LocalDateTime.of(2026, 6, 25, 19, 20);
        LocalDateTime ahora = LocalDateTime.now();

        Duration d = Duration.between(ahora, examen);

        long dias = d.toDays();
        long horas = d.toHours() % 24;

        System.out.println("Faltan " + dias + " días y " + horas + " horas");

        // Contar clases reales (ej: lunes y miércoles)
        int clases = 0;
        LocalDate fecha = ahora.toLocalDate();
        LocalDate examenFecha = examen.toLocalDate();

        while (fecha.isBefore(examenFecha)) {
            DayOfWeek dia = fecha.getDayOfWeek();
            if (dia == DayOfWeek.MONDAY || dia == DayOfWeek.WEDNESDAY) {
                clases++;
            }
            fecha = fecha.plusDays(1);
        }

        System.out.println("Cantidad de clases: " + clases);
    }
}
