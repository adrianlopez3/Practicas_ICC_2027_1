/**
 * Administra un conjunto de rutas de reparto construidas a partir de arreglos
 * paralelos de claves y destinos junto con una matriz de cargas diarias.
 *
 * @author Omar Romero Arzate
 * @author Adrian Lopez
 * @version 1.0
 */
public class CentroDistribucion {

    private String nombre;
    private RutaReparto[] rutas;

    /**
     * Crea el centro a partir de arreglos paralelos.
     *
     * @param nombre nombre del centro
     * @param claves claves de las rutas
     * @param destinos destinos de las rutas
     * @param cargas matriz de cargas
     */
    public CentroDistribucion(String nombre, String[] claves, String[] destinos, double[][] cargas) {
        this.nombre = nombre;
        rutas = new RutaReparto[cargas.length];
        // Creamos una ruta por cada indice
        for (int i = 0; i < cargas.length; i++) {
            rutas[i] = new RutaReparto(claves[i], destinos[i], cargas[i]);
        }
    }

    /**
     * Consulta el nombre del centro.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Consulta cuantas rutas hay.
     *
     * @return la cantidad de rutas
     */
    public int getCantidadRutas() {
        return rutas.length;
    }

    /**
     * Obtiene la ruta de un indice.
     *
     * @param indice posicion de la ruta
     * @return la ruta, o null si esta fuera de rango
     */
    public RutaReparto getRuta(int indice) {
        if (indice < 0 || indice >= rutas.length) {
            return null;
        }
        return rutas[indice];
    }

    /**
     * Busca una ruta por su clave.
     *
     * @param clave clave buscada
     * @return el indice, o -1 si no existe
     */
    public int buscarRuta(String clave) {
        // Revisamos ruta por ruta
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null && rutas[i].getClave().equals(clave)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Suma el peso de un dia en todas las rutas.
     *
     * @param dia dia a sumar
     * @return el peso total del dia
     */
    public double totalDia(Dia dia) {
        double suma = 0.0;
        // Sumamos el dia de cada ruta
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                suma = suma + rutas[i].getPeso(dia);
            }
        }
        return suma;
    }

    /**
     * Busca la ruta con mayor carga semanal.
     *
     * @return la ruta, o null si no hay rutas
     */
    public RutaReparto rutaMayor() {
        RutaReparto mayor = null;
        // Nos quedamos con la ruta mas cargada
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                if (mayor == null || rutas[i].cargaTotal() > mayor.cargaTotal()) {
                    mayor = rutas[i];
                }
            }
        }
        return mayor;
    }

    /**
     * Ordena una copia de las rutas de mayor a menor carga (burbuja).
     *
     * @return arreglo nuevo ordenado, sin null
     */
    public RutaReparto[] rutasOrdenadas() {
        int cantidad = 0;
        // Contamos las rutas que no son null
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                cantidad++;
            }
        }
        RutaReparto[] copia = new RutaReparto[cantidad];
        int posicion = 0;
        // Copiamos las rutas al arreglo nuevo
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                copia[posicion] = rutas[i];
                posicion++;
            }
        }
        // Ordenamiento burbuja: intercambiamos vecinos mal acomodados
        for (int i = 0; i < copia.length - 1; i++) {
            for (int j = 0; j < copia.length - 1 - i; j++) {
                if (copia[j].cargaTotal() < copia[j + 1].cargaTotal()) {
                    RutaReparto temporal = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temporal;
                }
            }
        }
        return copia;
    }
}
