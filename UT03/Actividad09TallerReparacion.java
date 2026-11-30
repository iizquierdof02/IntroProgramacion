public class Actividad09TallerReparacion {

    public static void main(String[] args) {

        /*
         * UT3 - ACTIVIDAD 9: TALLER DE REPARACIÓN
         *
         * Aplicamos variables, constantes y expresiones a un
         * contexto relacionado con SMR.
         */

        String cliente = "Alex";
        String equipo = "Portátil";
        String reparacion = "Sustitución de SSD";

        double precioHora = 28.0;
        double horasTrabajo = 1.5;
        double precioPieza = 59.90;

        final double IVA = 0.21;

        // ============================================================
        // PARTE 1. MANO DE OBRA
        // ============================================================
        // Calcula:
        // precioHora * horasTrabajo

        double manoObra = precioHora * horasTrabajo;

        // ============================================================
        // PARTE 2. BASE
        // ============================================================
        // Calcula el precio antes de impuestos:
        // mano de obra + pieza

        double base = manoObra + precioPieza;



        // ============================================================
        // PARTE 3. IVA
        // ============================================================
        // Calcula cuánto corresponde de IVA.

        double iva = base * IVA;


        // ============================================================
        // PARTE 4. TOTAL
        // ============================================================
        // Calcula el importe final.

        double importeFinal = base *IVA;

        // ============================================================
        // PARTE 5. INFORME
        // ============================================================
        // Muestra:
        //
        // TALLER SMR
        // Cliente: ...
        // Equipo: ...
        // Reparación: ...
        // Mano de obra: ... €
        // Pieza: ... €
        // IVA: ... €
        // TOTAL: ... €
        //
        // Comprueba los resultados manualmente o con calculadora.

        System.out.println("TALLER SMR");
        System.out.println("Cliente: " +cliente);
        System.out.println("Equipo: " +equipo);
        System.out.println("Reparacion: " +reparacion);
        System.out.println("Mano de Obra: " +manoObra);
        System.out.println("Pieza: " +precioPieza);
        System.out.println("IVA: " +iva);
        System.out.println("Total: " +importeFinal);
        

    }
}
