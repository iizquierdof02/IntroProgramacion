package UT06;
import java.util.Scanner;

public class EtiquetasPuestos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el número de puestos: ");
        int cantidad = teclado.nextInt();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser positiva");
        } else {
            for (int puesto = 1; puesto <= cantidad; puesto++) {
                System.out.println("Nº Puesto " + puesto);
            }
        }
        teclado.close();
    }
}
