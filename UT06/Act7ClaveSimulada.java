package UT06;
import java.util.Scanner;

public class Act7ClaveSimulada {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el PIN: ");

        int num = teclado.nextInt();
        int clave = 2468;

        while (num != clave) {
            System.out.println("Error. La clave no es válida ");
            System.out.println("Introduce el PIN: ");
         int num1 = teclado.nextInt();   

        }
        
        if (num == clave) {
            System.out.println("Acceso Permitido.");
        }
        teclado.close();
    }
}
