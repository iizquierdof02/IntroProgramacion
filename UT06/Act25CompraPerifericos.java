package UT06;

import java.util.Scanner;

public class Act25CompraPerifericos {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        double precioPeriferico = 0;
        int perifericosCaros = 0;

        for ( int numeroPeriferico = 1; numeroPeriferico <= 6; numeroPeriferico++) {
            System.out.println("Introduce el precio del perfierico: " +numeroPeriferico);
            precioPeriferico = teclado.nextDouble();

            while (precioPeriferico < 0 ) {
            System.out.println("Introduce el precio correcto del perfierico: " +numeroPeriferico);
            precioPeriferico = teclado.nextDouble();
            }

        }
teclado.close();
    }
}
