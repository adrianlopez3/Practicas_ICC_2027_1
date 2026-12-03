/**
 * Programa de consola para procesar pesos diarios recibidos por linea de comandos.
 *
 * @author Omar Romero Arzate
 * @author Adrian Lopez
 * @version 1.0
 */
public class ReporteCentro {

    /**
     * Punto de entrada por linea de comandos.
     *
     * @param args Argumentos esperados: {@code <nombreCentro> <peso1> [peso2 ...]}.
     */
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java -cp bin ReporteCentro <nombreCentro> <peso1> [peso2 ...]");
            return;
        }
        double[] pesos = new double[args.length - 1];
        double total = 0.0;
        // Convertimos cada argumento a numero y lo sumamos
        for (int i = 1; i < args.length; i++) {
            pesos[i - 1] = Double.parseDouble(args[i]);
            total = total + pesos[i - 1];
        }
        System.out.println("Centro: " + args[0]);
        System.out.println("Dias recibidos: " + pesos.length);
        System.out.println("Carga total: " + total + " kg");
        System.out.println("Promedio diario: " + AnalisisCarga.promedio(pesos) + " kg");
    }
}
