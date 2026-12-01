package UT06;
import java.util.Scanner;

public class Act19PuertosPanel {
  public static void main(String[] args) {
    
    Scanner teclado = new Scanner(System.in);

    System.out.println("Solicita un numero de puerto entre el 1 y 48: ");
    int puerto = teclado.nextInt();

    if (puerto < 1 || puerto > 48) {
        System.out.println("Error el numero introducido tiene que estar entre 1 y 48");

    } else {

      for (int valido = 1;  valido <= puerto; valido++) {
        System.out.println("Puerto: " +valido); 
    }

    }

    teclado.close();
  }  
}
