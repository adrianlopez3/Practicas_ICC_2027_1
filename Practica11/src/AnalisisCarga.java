/**
 * Utilidad para analizar matrices de cargas semanales.
 *
 * @author Omar Romero Arzate
 * @author Adrian Lopez
 * @version 1.0
 */
public class AnalisisCarga {

    /**
     * Calcula el promedio de un arreglo.
     *
     * @param pesos arreglo de pesos
     * @return el promedio, o 0.0 si es null o vacio
     */
    public static double promedio(double[] pesos) {
        if (pesos == null || pesos.length == 0) {
            return 0.0;
        }
        double suma = 0.0;
        // Sumamos todos los pesos
        for (int i = 0; i < pesos.length; i++) {
            suma = suma + pesos[i];
        }
        return suma / pesos.length;
    }
    /**
     * Calcula el promedio de cada fila.
     *
     * @param cargas matriz de cargas
     * @return arreglo de promedios, vacio si la matriz es null
     */
    public static double[] promedios(double[][] cargas) {
        if (cargas == null) {
            return new double[0];
        }
        double[] resultado = new double[cargas.length];
        // Un promedio por cada fila
        for (int i = 0; i < cargas.length; i++) {
            resultado[i] = promedio(cargas[i]);
        }
        return resultado;
    }
    /**
     * Suma la columna de un dia.
     *
     * @param cargas matriz de cargas
     * @param dia dia a sumar
     * @return la suma del dia, o 0.0 si no es posible
     */
    public static double totalDia(double[][] cargas, Dia dia) {
        if (cargas == null || dia == null) {
            return 0.0;
        }
        int columna = dia.ordinal();
        double suma = 0.0;
        // Sumamos la misma columna en cada fila valida
        for (int i = 0; i < cargas.length; i++) {
            if (cargas[i] != null && columna < cargas[i].length) {
                suma = suma + cargas[i][columna];
            }
        }
        return suma;
    }
    /**
     * Busca la fila con mayor carga semanal.
     *
     * @param cargas matriz de cargas
     * @return indice de la fila, o -1 si no hay datos
     */
    public static int rutaMayor(double[][] cargas) {
        if (cargas == null) {
            return -1;
        }
        int indiceMayor = -1;
        double mayor = 0.0;
        // Buscamos la fila con la suma mas grande
        for (int i = 0; i < cargas.length; i++) {
            if (cargas[i] != null && cargas[i].length > 0) {
                double suma = 0.0;
                // Sumamos la fila actual
                for (int j = 0; j < cargas[i].length; j++) {
                    suma = suma + cargas[i][j];
                }
                if (indiceMayor == -1 || suma > mayor) {
                    mayor = suma;
                    indiceMayor = i;
                }
            }
        }
        return indiceMayor;
    }
}
