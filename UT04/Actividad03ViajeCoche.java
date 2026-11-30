package UT04;   
import java.util.Scanner;

public class Actividad03ViajeCoche {

    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce la distancia del viaje: ");
        double distancia = teclado.nextDouble();

        System.out.println("Introduce el consumo medio del coche por cada 100 km: ");
        double consumoMedio = teclado.nextDouble();

        System.out.println("Introduce el precio de combustible por litro:  ");
        double precioCombustible = teclado.nextDouble();


        double litrosNecesarios = (distancia / 100)*consumoMedio;
        double costeEstimado = litrosNecesarios*precioCombustible;

        System.out.println("Los litros necesarios son: " +litrosNecesarios);
        System.out.println("El coste estimado del combustible es: "  +costeEstimado);

    teclado.close();
    }
    
}
