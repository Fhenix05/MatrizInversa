import java.io.*;
import java.util.*;

public class MatrizInversa {

    public static double[][] leerMatriz(String archivo) throws IOException {
        List<double[]> filas = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] valores = linea.trim().split("\\s+");
            double[] fila = new double[valores.length];
            for (int i = 0; i < valores.length; i++) {
                fila[i] = Double.parseDouble(valores[i]);
            }
            filas.add(fila);
        }
        br.close();

        double[][] matriz = new double[filas.size()][filas.get(0).length];
        for (int i = 0; i < filas.size(); i++) {
            matriz[i] = filas.get(i);
        }
        return matriz;
    }

    public static void main(String[] args) throws IOException {
        double[][] matriz = leerMatriz("matriz.txt");
        System.out.println("Matriz leída:");
        for (double[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }

    public static double[][] invertirMatriz(double[][] matriz) {
        int n = matriz.length;
        double[][] identidad = new double[n][n];
        for (int i = 0; i < n; i++) {
            identidad[i][i] = 1;
        }

        // Copia de la matriz original para no modificarla
        double[][] copia = new double[n][n];
        for (int i = 0; i < n; i++) {
            copia[i] = Arrays.copyOf(matriz[i], n);
        }

        // Gauss-Jordan
        for (int i = 0; i < n; i++) {
            double diag = copia[i][i];
            if (diag == 0) throw new ArithmeticException("Matriz singular, no tiene inversa");
            for (int j = 0; j < n; j++) {
                copia[i][j] /= diag;
                identidad[i][j] /= diag;
            }

            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = copia[k][i];
                    for (int j = 0; j < n; j++) {
                        copia[k][j] -= factor * copia[i][j];
                        identidad[k][j] -= factor * identidad[i][j];
                    }
                }
            }
        }
        return identidad;
    }
}
