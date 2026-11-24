package UT06;
import java.util.Scanner;

public class Act10IntentoDesbloqueo {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        int numero = 7315;
        int intento = 3;

        while ((intento >= 0 && intento <= 3 ) || numero == 7315) {

            System.out.println("Introduce el PIN: ");
        int pinEntrada = teclado.nextInt();
       
        if (pinEntrada == numero) {
            System.out.println("!Enhorabuena. Has acertado el PIN");

        } else if (pinEntrada <= 3 || numero == 7315 ) {
            
            System.out.println("El acesso ha sido permitido.");
            System.out.println("Se han utilizado: "  +intento +  "intentos");

        }  else {
            System.out.println("El acceso ha sido bloqueado");
            System.out.println("Se han utilizado:  "  + "intentos "  + intento);

        }

        }
teclado.close();

    
    }
}
