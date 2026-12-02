package UT05;
import java.util.Scanner;
public class Actividad10DiagnosticoPC {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        int ramGB = 0;
        double temperaturaPC = 0;
        double porcentajeLibre = 0;

        System.out.println("Introduce la RAM en (GB)");
        int ram = teclado.nextInt();

        System.out.println("Introduce el porcentaje libre: ");
        double porcentaje = teclado.nextDouble();

        System.out.println("Introduce la temperatura: ");
        double temperatura = teclado.nextDouble();

      if (ram <= 0 || porcentaje < 0 || porcentaje > 100 || temperatura < -20 || temperatura > 120) {
        
        System.out.println("Error. Datos introducidos no válidos");
        
      } else {

      }
    teclado.close();    
    }
    
}
