import java.io.*;
import java.util.*;

public class OrdenacionHash {

    public static void main(String[] args) {
        // TreeMap ordena automáticamente por la clave (Key)
        Map<Integer, String> tablaHash = new TreeMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("entrada_ordenacionhash.txt"));
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.contains(":")) {
                    String[] partes = linea.split(":");
                    int clave = Integer.parseInt(partes[0].trim());
                    String valor = partes[1].trim();
                    tablaHash.put(clave, valor);
                }
            }
            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter("salida_ordenacionhash.txt"));
            bw.write("Ordenacion Hash Resultado:\n");
            
            for (Map.Entry<Integer, String> entrada : tablaHash.entrySet()) {
                bw.write("Clave " + entrada.getKey() + " => " + entrada.getValue() + "\n");
            }
            bw.close();

            System.out.println("Proceso Ordenacion Hash terminado.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}