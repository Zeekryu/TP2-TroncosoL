package resolTroncosoL;

import java.util.Scanner;

public class Ejercicio9 {
    public static void ejecutar() {
        int[] billetes = {20000,10000,1000,500,200,100,50,20,10};

        Scanner sc = new Scanner(System.in);
        System.out.print("Monto: ");
        int monto = sc.nextInt();

        for (int b : billetes) {
            int cantidad = monto / b;
            if (cantidad > 0) {
                System.out.println(b + ": " + cantidad);
                monto %= b;
            }
        }
    }
}
