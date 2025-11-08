// Ejercicio 3.3: Suma de Elementos de un Array (recursivo)
// Autor: (deja tu nombre)
import java.util.Arrays;

public class SumarArray {
    // Punto de entrada amigable: suma todos los elementos del arreglo.
    public static long sumarArray(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("arr no debe ser null");
        return sumarArray(arr, 0);
    }

    // Versión recursiva con índice
    public static long sumarArray(int[] arr, int index) {
        if (index >= arr.length) return 0L;              // Caso base
        return arr[index] + sumarArray(arr, index + 1);  // Caso recursivo
    }

    public static void main(String[] args) {
        int[] datos = {2, 4, 6, 8};
        System.out.println("Array: " + Arrays.toString(datos));
        System.out.println("Suma = " + sumarArray(datos)); // 20
    }
}
