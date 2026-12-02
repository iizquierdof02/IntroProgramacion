package UT05;

import java.util.Scanner;

public class Actividad06EspacioDisco {

    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el porcentaje libre del disco: ");

        double espacioLibre = teclado.nextDouble();

        if ((espacioLibre < 0.0 || espacioLibre > 100)) {
            System.out.println("Error. Valor fuera de rango tiene que estar entre 0 y 100");

        }  if (espacioLibre <= 10) {
            System.out.println("Estado Crtitico");

        } else if (espacioLibre >= 10 && espacioLibre<= 25) {

            System.out.println("Estado Bajo");

            
        } else {
            System.out.println("Estado Correcto");
        }
        teclado.close();
    }
}