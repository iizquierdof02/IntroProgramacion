package UT06;
import java.util.Scanner;

public class Act8AvisosCierre {
public static void main(String[] args) {
    
    Scanner teclado = new Scanner(System.in);

    System.out.println("Introduce un código de incidencia: ");
    

     int cod = teclado.nextInt();

    while (cod >= 0) {
    if (cod == 0) {
        
        System.out.println("Incidencia 1" + cod +  "positivo");

    }    else {

    }
       System.out.println("Error. Código no registrado");

    }

}    
}
