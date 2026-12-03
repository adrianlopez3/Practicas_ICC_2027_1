/**
 * Modela una ruta de reparto encapsulando su clave, ciudad destino y un arreglo
 * con las cargas diarias registradas en kilogramos.
 *
 * @author Omar Romero Arzate
 * @author Adrian Lopez
 * @version 1.0
 */
public class RutaReparto {

    private String clave;
    private String destino;
    private double[] cargas;

    /**
     * Crea una ruta de reparto.
     *
     * @param clave clave de la ruta
     * @param destino ciudad destino
     * @param cargas cargas diarias en kg
     */
    public RutaReparto(String clave, String destino, double[] cargas) {
        this.clave = clave;
        this.destino = destino;
        this.cargas = cargas;
    }

    /**
     * Consulta la clave.
     *
     * @return la clave
     */
    public String getClave() {
        return clave;
    }

    /**
     * Consulta el destino.
     *
     * @return el destino
     */
    public String getDestino() {
        return destino;
    }

    /**
     * Consulta el peso de un dia.
     *
     * @param dia dia a consultar
     * @return el peso, o 0.0 si no existe
     */
    public double getPeso(Dia dia) {
        if (dia == null || dia.ordinal() >= cargas.length) {
            return 0.0;
        }
        return cargas[dia.ordinal()];
    }

    /**
     * Suma las cargas de la semana.
     *
     * @return la carga total
     */
    public double cargaTotal() {
        double suma = 0.0;
        // Sumamos cada dia
        for (int i = 0; i < cargas.length; i++) {
            suma = suma + cargas[i];
        }
        return suma;
    }

    /**
     * Calcula el promedio diario.
     *
     * @return el promedio
     */
    public double promedioDiario() {
        return AnalisisCarga.promedio(cargas);
    }

    /**
     * Representa la ruta como texto.
     *
     * @return clave, destino y carga total
     */
    @Override
    public String toString() {
        return clave + ", destino: " + destino + ", total carga: " + cargaTotal();
    }
}
