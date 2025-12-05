import java.util.List;

public class ImprimirTabla {

    public static void imprimir(List<FilaFrecuencia> tabla, int totalDatos) {

        System.out.println("        TABLA DE FRECUENCIAS DE LA VARIABLE");
        System.out.println("                MEDIOS DE TRANSPORTE\n");

        System.out.printf("%-10s %-10s %-18s %-10s%n", "MT", "f", "fr", "%");
        System.out.println("--------------------------------------------------------------");

        double sumaFR = 0.0;
        double sumaPorcentaje = 0.0;

        for (FilaFrecuencia fila : tabla) {
            sumaFR += fila.fr;
            sumaPorcentaje += fila.porcentaje;

            double fr = fila.fr;
            int porcentajeEntero = (int) Math.round(fila.porcentaje);

            System.out.printf(
                    "%-10s %-10d %d/%d = %.2f     %-10s%n",
                    fila.mt,
                    fila.f,
                    fila.f,
                    totalDatos,
                    fr,
                    porcentajeEntero + "%"
            );
        }

        System.out.println("--------------------------------------------------------------");
        System.out.printf(
                "%-10s %-10d %-18s %-10s%n",
                "",
                totalDatos,
                "1.00",
                "100%"
        );
    }
}
