package resolTroncosoL;

import java.util.Scanner;

public class Ejercicio8 {

    public static double kmNormal(double litros) {
        return (litros / 8) * 100;
    }

    public static double kmDesigual(double litros) {
        double consumo = 8 * 1.15;
        return (litros / consumo) * 100;
    }

    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Litros: ");
        double litros = sc.nextDouble();

        System.out.println("Km normal: " + kmNormal(litros));
        System.out.println("Km desigual: " + kmDesigual(litros));
    }
}
