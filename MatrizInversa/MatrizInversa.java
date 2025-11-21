import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MatrizInversa {

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("entrada_matrizinversa.txt"));
            List<double[]> filas = new ArrayList<>();
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                double[] fila = new double[partes.length];
                for (int i = 0; i < partes.length; i++) {
                    fila[i] = Double.parseDouble(partes[i].trim());
                }
                filas.add(fila);
            }
            br.close();

            int n = filas.size();
            double[][] matriz = new double[n][n];
            for(int i=0; i<n; i++) matriz[i] = filas.get(i);

            double[][] inversa = calcularInversa(matriz);

            BufferedWriter bw = new BufferedWriter(new FileWriter("salida_matrizinversa.txt"));
            bw.write("Matriz Inversa Resultado:\n");
            for (double[] fila : inversa) {
                for (double val : fila) {
                    bw.write(String.format("%.2f\t", val));
                }
                bw.write("\n");
            }
            bw.close();
            System.out.println("Proceso Matriz Inversa terminado.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static double[][] calcularInversa(double[][] m) throws Exception {
        int n = m.length;
        double[][] a = new double[n][2 * n];

        for (int i = 0; i < n; i++) {
            System.arraycopy(m[i], 0, a[i], 0, n);
            a[i][i + n] = 1;
        }

        for (int i = 0; i < n; i++) {
            double pivot = a[i][i];
            if (Math.abs(pivot) < 1e-10) throw new Exception("No tiene inversa");
            for (int j = 0; j < 2 * n; j++) a[i][j] /= pivot;
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = a[k][i];
                    for (int j = 0; j < 2 * n; j++) a[k][j] -= factor * a[i][j];
                }
            }
        }

        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++) System.arraycopy(a[i], n, inv[i], 0, n);
        return inv;
    }
}