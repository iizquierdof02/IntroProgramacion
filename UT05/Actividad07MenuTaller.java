package UT05;
import java.util.Scanner;

public class Actividad07MenuTaller {
    public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in); 

    int limpieza = 20;
    int instalacion = 45;
    int sustitucion = 30;


        System.out.println("Introduce una opcion numerica: ");

        int opcion = teclado.nextInt();

        switch (opcion) {

            case 1:
                if (opcion == 1) {
                    System.out.println("Opcion 1: Limpieza "  +limpieza   +  " euros ");
                 break;   
                }
                
             case 2:
                if (opcion == 2) {

                System.out.println("Opcion 2: Instalacion de Sistema Operativo " +instalacion +  " euros");

                break; 

                }
                case 3:
                if (opcion == 3) {
                System.out.println("Opcion 3: Sustitucion de RAM " +instalacion + " euros");
                break;     
                    }    

            default:
                System.out.println("Error la opción elegida no existe");
                break;
        }

    teclado.close();
    }

    


}
