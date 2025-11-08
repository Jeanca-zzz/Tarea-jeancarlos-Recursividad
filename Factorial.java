// Ejercicio 2.1: Factorial de un Número (recursivo)
// Autor: (deja tu nombre)
public class Factorial {
    // Calcula n! de forma recursiva. Asume n >= 0.
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n == 0 || n == 1) return 1L;                // Caso base
        return n * factorial(n - 1);                    // Caso recursivo
    }

    // Pruebas rápidas
    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));   // 120
        System.out.println("7! = " + factorial(7));   // 5040
    }
}
