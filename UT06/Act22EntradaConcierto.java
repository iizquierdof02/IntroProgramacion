package UT06;
import java.util.Scanner;

public class Act22EntradaConcierto {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        int entradas = 0;
        double precioEntrada = 0;


        System.out.println("Introduce la cantidad de entradas: ");

        entradas = teclado.nextInt();

        System.out.println("Introduce el precio de la entrada: ");

        precioEntrada = teclado.nextDouble();

        if ((entradas < 1 && entradas >8) || (precioEntrada < 0))  {
            
            System.out.println("Dato erroneos Entradas: " +entradas + "Precio Entrada: " +precioEntrada);
            
        } else {

            for (int contador = 1; contador <= entradas; contador++) {
                System.out.println( "Precio De " +contador +  " Entrada " +(contador*entradas));
            }
        }


        teclado.close();
    }
}
