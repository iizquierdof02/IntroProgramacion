public class Actividad04Operadores {

    public static void main(String[] args) {

        /*
         * UT3 - ACTIVIDADES 4: OPERADORES Y EXPRESIONES
         */

        // ============================================================
        // ACTIVIDAD 1. VOLUMEN DE ENTRENAMIENTO
        // ============================================================
        /*
        int series = 4;
        int repeticiones = 10;
        double peso = 40.0;

        double volumen = series * repeticiones * peso;
        System.out.println("El volumen es: " + volumen);


        // El volumen se calcula:
        // series * repeticiones * peso
        //
        // Crea una variable volumen, realiza el cálculo y muéstralo.

        */

        // ============================================================
        // ACTIVIDAD 2. PLAN DEL SÁBADO
        // ============================================================
        /*
        int personas = 5;
        double entrada = 12.0;
        double cena = 45.0;
        double transporte = 20.0;

        // IMPORTANTE:
        // cena y transporte representan el coste TOTAL del grupo.
        // entrada representa el precio de UNA entrada.
        //
        // Calcula:
        // - coste de todas las entradas;
        // - coste total del plan;
        // - coste por persona.
        //
        // Muestra los tres resultados.

        double costeEntradas = entrada * personas;
        double costeTotal = costeEntradas + transporte + cena;

        double costePorpersona = costeTotal /personas;

        System.out.println(costeEntradas);
        System.out.println(costeTotal);
        System.out.println(costePorpersona);

        // ============================================================
        // ACTIVIDAD 3. REBAJAS
        // ============================================================
        double precioSudadera = 55.0;
        double descuento = 0.20;

        // Calcula:
        // - cuánto dinero se descuenta;
        // - cuál es el precio final.
        //
        // Muestra:
        // Precio original: ...
        // Descuento: ...
        // Precio final: ...
        */

        // ============================================================
        // ACTIVIDAD 4. MARCADOR
        // ============================================================
        int puntos = 1200;
        
        System.out.println("La puntuacion inicial es: " +puntos);
        puntos+=250;

        System.out.println("La puntacion es: " +puntos);

        puntos-=100;

        System.out.println("La puntuacion final es: " +puntos);



        // El jugador consigue 250 puntos más.
        // Actualiza la variable utilizando +=
        //
        // Después pierde 100 puntos.
        // Actualízala utilizando -=
        //
        // Muestra la puntuación final.

    }
}
