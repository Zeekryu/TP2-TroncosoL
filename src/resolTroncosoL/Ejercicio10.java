package resolTroncosoL;

import java.util.Scanner;

public class Ejercicio10 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        int n = 10;
        String[] alumnos = new String[n];
        double[] notas = new double[n];
        String[] resultados = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Alumno: ");
            alumnos[i] = sc.next();

            double nota;
            do {
                System.out.print("Nota (0-10): ");
                nota = sc.nextDouble();
            } while (nota < 0 || nota > 10);

            notas[i] = nota;

            if (nota < 5) resultados[i] = "Suspenso";
            else if (nota < 7) resultados[i] = "Bien";
            else if (nota < 9) resultados[i] = "Notable";
            else resultados[i] = "Sobresaliente";
        }

        System.out.println("\nResultados:");
        for (int i = 0; i < n; i++) {
            System.out.println(alumnos[i] + " - " + notas[i] + " - " + resultados[i]);
        }
    }
}
