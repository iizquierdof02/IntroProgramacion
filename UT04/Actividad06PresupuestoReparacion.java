package UT04;
import java.util.Scanner;

public class Actividad06PresupuestoReparacion {
public static void main(String[] args) {
    
    Scanner teclado = new Scanner(System.in);

    System.out.println("Introduce el nombre del equipo: ");
    
    String nombreEquipo = teclado.nextLine();

    System.out.println("Introduce el coste de los componentes: ");
    double coste = teclado.nextDouble();

    System.out.println("Introduce las horas de trabajo: ");

    int horaTrabajo = teclado.nextInt();

    
    System.out.println("Introduce el precio de una hora de mano de obra: ");

    double precioHora = teclado.nextDouble();

    
}    
}
