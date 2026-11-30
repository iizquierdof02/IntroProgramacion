package UT06;
import java.util.Scanner;
public class RondaTemperatura {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        int aceptadas = 0;

        for ( int equipo = 1; equipo <= 4; equipo++) {
          System.out.println("Introduce la temperatura del equipo " +equipo + ":");

          int temperatura = teclado.nextInt();

         if (temperatura  == -1) {
            System.out.println("Ronda Interrumpida");
            break;

         }  
         if (temperatura <0) {
            System.out.println("Temperatura incorrecta");
            continue;

         }
         aceptadas++;

         if (temperatura >= 80) {
            System.out.println("Revisar ventilación");

         } else {
            System.out.println("Temperatura aceptada");

         }

        }
        System.out.println("Lecturas Aceptadas: " +aceptadas);
        teclado.close();

    }
}
