public class Actividad08Festival {

    public static void main(String[] args) {

        /*
         * UT3 - ACTIVIDAD 8: PRESUPUESTO PARA UN FESTIVAL
         *
         * En esta actividad tendrás que combinar varios conceptos.
         */

        String festival = "Summer Sound";
        int personas = 3;
        int dias = 2;

        double precioEntrada = 65.0;       // por persona
        double alojamientoNoche = 90.0;    // precio total de una habitación
        double gastoComidaDia = 25.0;      // por persona y día
        double transporte = 75.0;          // coste total del grupo

        final int NOCHES = 2;

        // ============================================================
        // PARTE 1
        // ============================================================
        // Calcula el coste TOTAL de las entradas.

        double costeTotalE = personas *precioEntrada;


        // ============================================================
        // PARTE 2
        // ============================================================
        // Calcula el coste TOTAL del alojamiento.

        double costeTotalA = NOCHES *alojamientoNoche;


        // ============================================================
        // PARTE 3
        // ============================================================
        // Calcula cuánto gastará TODO el grupo en comida.
        //
        // Ten en cuenta:
        // personas, días y gasto diario por persona.
        
        double costeTotalG = (personas *dias *gastoComidaDia);


        // ============================================================
        // PARTE 4
        // ============================================================
        // Calcula el presupuesto total:
        //
        // entradas + alojamiento + comida + transporte

        double presupuestoTotal = costeTotalE  + costeTotalA + costeTotalG +transporte; 


        // ============================================================
        // PARTE 5
        // ============================================================
        // Calcula el coste final por persona.

        double costeFinal = presupuestoTotal / personas;

        // ============================================================
        // PARTE 6
        // ============================================================
        // Muestra un resumen claro:
        //
        // FESTIVAL: ...
        // Personas: ...
        // Días: ...
        // Entradas: ... €
        // Alojamiento: ... €
        // Comida: ... €
        // Transporte: ... €
        // TOTAL: ... €
        // POR PERSONA: ... €
        //
        // Cambia después los valores iniciales y comprueba
        // que todos los cálculos se actualizan.

        System.out.println("Festival: " +festival);
        System.out.println("Personas: " +personas);
        System.out.println("Dias: " +dias);
        System.out.println("Entradas: " +precioEntrada);
        System.out.println("Alojamiento: " +alojamientoNoche);
        System.out.println("Comida: " +costeTotalG);
        System.out.println("Transporte: " +transporte);
        System.out.println("Coste Total: " +presupuestoTotal);
        System.out.println("Coste Final Persona: " +costeFinal);


    }
}
