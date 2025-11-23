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
}
