/**
 * Pruebas para las clases: Dia, AnalisisCarga, RutaReparto y
 * CentroDistribucion. 
 *
 * @author Omar Romero Arzate
 * @author Adrian Lopez
 * @version 1.0
 */
public class PruebaDistribucion {

    
    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /**
     * Ejecuta las verificaciones de las Partes 1, 2 y 4, ademas de tu prueba propia.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        /* 
         * Completa cada bloque usando el metodo auxiliar verificar(...)
         *  conforme avances en la implementacion de cada inciso.
        */
        System.out.println("================================================================================");
        System.out.println("  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)");
        System.out.println("================================================================================\n");

        // ---------------------------------------------------------------------
        // PARTE 1: ANALISIS TABULAR DE CARGAS (MATRIZ 2D Y ENUM DIA)
        // ---------------------------------------------------------------------
        System.out.println(">>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):");
        double[][] cargas = {
            { 10.5, 12.0, 14.5, 11.5, 13.5 }, // Ruta-0: Suma = 62.0, Prom = 12.4
            { 20.5, 18.0, 22.5, 19.5, 21.5 }, // Ruta-1: Suma = 102.0, Prom = 20.4
            {  8.5,  9.0, 10.5, 11.5, 12.5 }  // Ruta-2: Suma = 52.0, Prom = 10.4
        };

        double[] proms = AnalisisCarga.promedios(cargas);
        verificar("[1.1a] Promedios de Ruta-1 y Ruta-0",
                  AnalisisCarga.promedio(cargas[1]) == 20.4 && AnalisisCarga.promedio(cargas[0]) == 12.4, "");
        verificar("[1.1b] Promedio de null y vacio es 0.0",
                  AnalisisCarga.promedio(null) == 0.0 && AnalisisCarga.promedio(new double[0]) == 0.0, "");
        verificar("[1.2] Promedios por fila",
                  proms.length == 3 && proms[0] == 12.4 && proms[1] == 20.4 && proms[2] == 10.4, "");
        verificar("[1.3a] Total de martes y miercoles",
                  AnalisisCarga.totalDia(cargas, Dia.MARTES) == 39.0
                  && AnalisisCarga.totalDia(cargas, Dia.MIERCOLES) == 47.5, "");
        verificar("[1.3b] Total con null es 0.0",
                  AnalisisCarga.totalDia(cargas, null) == 0.0 && AnalisisCarga.totalDia(null, Dia.LUNES) == 0.0, "");
        verificar("[1.4] Ruta mayor",
                  AnalisisCarga.rutaMayor(cargas) == 1 && AnalisisCarga.rutaMayor(null) == -1, "");

        // ---------------------------------------------------------------------
        // PARTE 2.A: RUTAREPARTO (OBJETO PARA UNA FILA)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):");

        RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);
        verificar("[2.1a] Clave y destino",
                  ruta0.getClave().equals("Ruta-0") && ruta0.getDestino().equals("Monterrey"), "");
        verificar("[2.1b] Peso por dia",
                  ruta0.getPeso(Dia.LUNES) == 10.5 && ruta0.getPeso(Dia.MIERCOLES) == 14.5
                  && ruta0.getPeso(null) == 0.0, "");
        verificar("[2.2a] Carga total", ruta0.cargaTotal() == 62.0, "");
        verificar("[2.2b] Promedio diario", ruta0.promedioDiario() == 12.4, "");
        String texto = ruta0.toString();
        verificar("[2.3] toString",
                  texto.contains("Ruta-0") && texto.contains("Monterrey") && texto.contains("62.0"), texto);

        // ---------------------------------------------------------------------
        // PARTE 2.B: CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):");
        String[] claves = { "Ruta-0", "Ruta-1", "Ruta-2" };
        String[] destinos = { "Monterrey", "Guadalajara", "Oaxaca" };

        CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);
        verificar("[2.4a] Cantidad y destino",
                  centro.getCantidadRutas() == 3 && centro.getRuta(1).getDestino().equals("Guadalajara"), "");
        verificar("[2.4b] Indice fuera de rango", centro.getRuta(10) == null && centro.getRuta(-1) == null, "");
        verificar("[2.5] Busqueda por clave",
                  centro.buscarRuta("Ruta-1") == 1 && centro.buscarRuta("Ruta-9") == -1, "");
        verificar("[2.6a] Total por dia",
                  centro.totalDia(Dia.MARTES) == 39.0 && centro.totalDia(Dia.MIERCOLES) == 47.5, "");
        verificar("[2.6b] Ruta mayor", centro.rutaMayor().getClave().equals("Ruta-1"), "");

        // ---------------------------------------------------------------------
        // PARTE 4 (RETO): COPIA Y ORDENAMIENTO POR CARGA SEMANAL
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):");

        RutaReparto[] orden = centro.rutasOrdenadas();
        verificar("[4.1a] Orden de mayor a menor",
                  orden.length == 3 && orden[0].getClave().equals("Ruta-1")
                  && orden[1].getClave().equals("Ruta-0") && orden[2].getClave().equals("Ruta-2"), "");
        verificar("[4.1b] El original no cambia",
                  centro.getRuta(0).getClave().equals("Ruta-0") && centro.getRuta(1).getClave().equals("Ruta-1")
                  && centro.getRuta(2).getClave().equals("Ruta-2"), "");

        System.out.println("\n================================================================================");
        System.out.println("  RESUMEN FINAL: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas.");
        System.out.println("================================================================================");

        // Prueba personalizada (Parte 5.2)

        System.out.println("\n>>> 5. PRUEBA PERSONALIZADA:");
        // Usamos 4 rutas (y no 3 como en la tabla) para probar el reto con otro tamano
        String[] misClaves = { "ROLO-01", "ROLO-02", "ROLO-03", "ROLO-04" };
        String[] misDestinos = { "Zacatecas", "Guadalajara", "Monterrey", "Puebla" };
        double[][] misCargas = {
            { 5.0, 6.0, 7.0, 8.0, 9.0 },
            { 15.0, 14.0, 13.0, 12.0, 11.0 },
            { 25.0, 24.0, 23.0, 22.0, 21.0 },
            { 20.0, 19.0, 18.0, 17.0, 16.0 }
        };
        CentroDistribucion propio = new CentroDistribucion("Centro ROLO", misClaves, misDestinos, misCargas);
        System.out.println("\nCentro: " + propio.getNombre());
        // Resumen de cada ruta
        for (int i = 0; i < propio.getCantidadRutas(); i++) {
            System.out.println(" " + propio.getRuta(i));
        }
        System.out.println("Total del lunes: " + propio.totalDia(Dia.LUNES));
        System.out.println("Rutas ordenadas por carga:");
        RutaReparto[] misOrdenadas = propio.rutasOrdenadas();
        // Imprimimos de mayor a menor
        for (int i = 0; i < misOrdenadas.length; i++) {
            System.out.println(misOrdenadas[i]);
        }


    }

    /**
     * Registra y reporta en consola el resultado de una verificacion.
     *
     * @param descripcion Que comportamiento se esta evaluando.
     * @param condicion Resultado booleano esperado ({@code true} si pasa la prueba).
     * @param detalle Informacion diagnostica a mostrar solo si falla.
     */
    private static void verificar(String descripcion, boolean condicion, String detalle) {
        totalPruebas++;
        if (condicion) {
            pruebasExitosas++;
            System.out.println("[OK]    " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion
                    + (detalle.isEmpty() ? "" : " -> " + detalle));
        }
    }
}
