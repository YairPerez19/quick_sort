import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Persistencia {

    // 1. Cuenta el numero de lineas que tiene un archivo
    int countFileLines(String nombreArchivo) {
        File file; 
        FileReader reader; 
        BufferedReader bufer; 
        int numLines = 0;

        try {
            file = new File("C:\\" + nombreArchivo);
            reader = new FileReader(file);
            bufer = new BufferedReader(reader);
            while ((bufer.readLine()) != null) {
                numLines++;
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error al contar líneas del archivo " + nombreArchivo + ": " + e.toString());
        }
        return numLines;
    }

    // 2. Lee un archivo de números y lo convierte en un arreglo de enteros
    public int[] fileToIntArray(String nombreArchivo) {
        File file; 
        FileReader reader; 
        BufferedReader bufer; 
        String linea; 
        int[] array = null; 
        int i = 0; 
        int t; 
        try {
            t = countFileLines(nombreArchivo);
            if (t == 0) return new int[0];
            
            array = new int[t];
            file = new File("C:\\archivos\\" + nombreArchivo); 
            reader = new FileReader(file); 
            bufer = new BufferedReader(reader);
            
            while ((linea = bufer.readLine()) != null) {
                array[i] = Integer.parseInt(linea.trim()); 
                i++;
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo " + nombreArchivo + ": " + e.toString());
            return null;
        }
        return array;
    }

    // 3. Crea un archivo con información de un arreglo
    public void writeIntArrayToFile(String nombreArchivo, int[] array) {
        FileWriter file;
        PrintWriter writer;
        try {
            file = new FileWriter("c:\\archivos\\" + nombreArchivo);
            writer = new PrintWriter(file);
            for (int unDato : array) {
                writer.println(unDato);
            }
            file.close();
            System.out.println("Archivo '" + nombreArchivo + "' creado y guardado con éxito.");
        } catch (Exception e) {
            System.out.println("Error al crear el archivo: " + e.toString());
        }
    }

    // 4. Suma los elementos de dos arreglos posición por posición
    public int[] sumTwoArrays(int[] arr1, int[] arr2) {
        int length = Math.min(arr1.length, arr2.length);
        int[] resultArray = new int[length];

        for (int i = 0; i < length; i++) {
            resultArray[i] = arr1[i] + arr2[i];
        }
        return resultArray;
    }

    // 5. Calcula la suma total de todos los elementos en un arreglo
    public int sumArrayElements(int[] array) {
        int totalSum = 0;
        for (int value : array) {
            totalSum += value;
        }
        return totalSum;
    }
}