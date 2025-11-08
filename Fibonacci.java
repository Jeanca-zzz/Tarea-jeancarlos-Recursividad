// Ejercicio 3.1: Serie de Fibonacci (recursivo)
// Autor: (deja tu nombre)
public class Fibonacci {
    // Retorna el n-ésimo término (convention: f(0)=0, f(1)=1)
    public static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n == 0) return 0L;                           // Caso base
        if (n == 1) return 1L;                           // Caso base
        return fibonacci(n - 1) + fibonacci(n - 2);      // Caso recursivo
    }

    // Imprime los primeros n términos de Fibonacci separados por espacio
    public static void imprimirSerie(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i));
            if (i < n - 1) System.out.print(" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("f(10) = " + fibonacci(10)); // 55
        System.out.print("Primeros 12 términos: ");
        imprimirSerie(12); // 0 1 1 2 3 5 8 13 21 34 55 89
    }
}
