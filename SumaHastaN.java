// Ejercicio 2.2: Suma de Números del 1 al N (recursivo)
// Autor: (deja tu nombre)
public class SumaHastaN {
    // Retorna 1 + 2 + ... + n. Asume n >= 1.
    public static long sumaHastaN(int n) {
        if (n < 1) throw new IllegalArgumentException("n debe ser >= 1");
        if (n == 1) return 1L;                          // Caso base
        return n + sumaHastaN(n - 1);                   // Caso recursivo
    }

    public static void main(String[] args) {
        System.out.println("suma(5) = " + sumaHastaN(5)); // 15
        System.out.println("suma(10) = " + sumaHastaN(10)); // 55
    }
}
