package UT05;
import java.util.Scanner;

public class Actividad08ZonaConcierto {

    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        int zonaA = 50;
        int zonaB = 35;
        int zonaC = 20;


        System.out.println("Introduce una zona de Concierto A,B o C: ");

       String zona = teclado.nextLine().toUpperCase();

       switch (zona) {

        case "A":
        System.out.println("Zona A: " +zonaA + " euros");
        break;

       case "B":
        System.out.println("Zona B: " +zonaB + " euros");
        break;

        case "C":
            System.out.println("Zona C: " +zonaC + " euros");
            break;

        default:
            System.out.println("Error. Zona introducida no válida");

            break;
       }

       teclado.close();
}
}
 

        
       