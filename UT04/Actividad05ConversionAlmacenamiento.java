package UT04;
import java.util.Scanner;
public class Actividad05ConversionAlmacenamiento {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce la capacidad de información en GB:  ");
        
        double gigabytes = teclado.nextDouble();

        double megabytes =  gigabytes*1024;
        double kilobytes = gigabytes*1024;


    System.out.println("Capacidad GB: " +gigabytes  +  " Equivale a  MB: " + megabytes);
    System.out.println("Capacidad GB: " +gigabytes +  " Equivale a KB: " +kilobytes);

   teclado.close();

    }
}
