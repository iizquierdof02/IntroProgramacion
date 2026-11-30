public class Actividad10RetoPresupuesto {

    public static void main(String[] args) {

        /*
         * UT3 - RETO FINAL: MI PRESUPUESTO
         *
         * En este reto tendrás menos ayuda.
         *
         * No necesitas Scanner, if ni bucles.
         * Utiliza únicamente lo estudiado en la UT3.
         */

        // ============================================================
        // SITUACIÓN
        // ============================================================
        //
        // Imagina que quieres organizar tu presupuesto mensual.
        //
        // Debes tener en cuenta, como mínimo:
        //
        // - dinero disponible al comenzar el mes;
        // - gimnasio;
        // - transporte;
        // - teléfono;
        // - plataformas o suscripciones;
        // - salidas/ocio;
        // - alguna compra prevista.
        //
        // Puedes cambiar las categorías por otras que te interesen.



        // ============================================================
        // PARTE 1. DATOS
        // ============================================================
        // Decide qué variables necesitas.
        //
        // No se indican los tipos: elígelos tú.
        //
        // Utiliza valores inventados, no es necesario utilizar
        // información personal real.

        double dineroDisponible = 50.25;
        double gimnasio = 25.5;
        double transporte = 95.87;
        double telefono = 25.21;
        double suscripciones = 24.95;
        double salidas = 35.70;
        double compras = 140.65;




        // ============================================================
        // PARTE 2. CÁLCULOS
        // ============================================================
        // Calcula:
        //
        // - total de gastos;
        // - dinero restante;
        // - porcentaje del dinero inicial que has gastado.
        //
        // Piensa en qué operación necesitas para cada resultado.

        double totalGastos = dineroDisponible+gimnasio+transporte+telefono+suscripciones+salidas+compras;
        double dineroRestante = dineroDisponible -totalGastos;
        double dineroInicial = (totalGastos / dineroDisponible) *100;





        // ============================================================
        // PARTE 3. SALIDA
        // ============================================================
        // Muestra un resumen claro.
        //
        // Por ejemplo:
        //
        // MI PRESUPUESTO
        // --------------------
        // Disponible: ...
        // Gimnasio: ...
        // Transporte: ...
        // ...
        // Total gastos: ...
        // Dinero restante: ...
        // Porcentaje gastado: ... %
        //
        // Diseña tú la salida final.

        System.out.println("MI PRESUPUESTO");
        System.out.println("Dinero Disponible: " +dineroDisponible);
        System.out.println("Gimnasio: " +gimnasio);
        System.out.println("Transporte: " +transporte);

        System.out.println("Total Gastos: " +totalGastos);
        System.out.println("Dinero Restante: " +dineroRestante);
        System.out.println("Porcentaje Gastado: " +dineroInicial);
        



        // ============================================================
        // PARTE 4. COMPROBACIÓN
        // ============================================================
        // Cambia varios valores iniciales y vuelve a ejecutar.
        //
        // Comprueba:
        // - ¿se actualizan todos los resultados?
        // - ¿los tipos elegidos siguen teniendo sentido?
        // - ¿hay algún valor que debería ser constante?
        // - ¿los nombres de las variables son claros?

    }
}
