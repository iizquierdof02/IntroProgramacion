package UT06;
import java.util.Scanner;
public class Act18TablaMultiplicar {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un número entero del 1 al 10: ");

        int num = teclado.nextInt();

        System.out.println("Tabla de Multiplicar del " +num + ":");
        for ( int tabla = 1; tabla <= 10; tabla++) {

            int resultado = num*tabla;

         System.out.println("La operacion es: " +num + " * " +tabla +   " = "  + resultado);

        }
    teclado.close();    
    }
}
