package resolTroncosoL;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 al 10 - Ejecutar ejercicio");
            System.out.println("0 - Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> Ejercicio1.ejecutar();
                case 2 -> Ejercicio2.ejecutar();
                case 3 -> Ejercicio3.ejecutar();
                case 4 -> Ejercicio4.ejecutar();
                case 5 -> Ejercicio5.ejecutar();
                case 6 -> Ejercicio6.ejecutar();
                case 7 -> Ejercicio7.ejecutar();
                case 8 -> Ejercicio8.ejecutar();
                case 9 -> Ejercicio9.ejecutar();
                case 10 -> Ejercicio10.ejecutar();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);

        sc.close();
    }
}
