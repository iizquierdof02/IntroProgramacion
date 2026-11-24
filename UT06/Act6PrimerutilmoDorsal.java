package UT06;
import java.util.Scanner;

public class Act6PrimerutilmoDorsal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        
        System.out.println("Introduce el primer dorsal: ");
         int primero = teclado.nextInt();

         System.out.println("Introduce el último dorsal: ");
         int ultimo = teclado.nextInt();
       

         if (primero <= ultimo) {
            int dorsal = primero;

         while (dorsal <= ultimo) {
            System.out.println("Dorsal: " +dorsal);
            dorsal++;
         }  
         } else {
            System.out.println("Aviso. El primer dorsal no puede ser mayor que el último");

         }
       teclado.close();  
        
    }
}
