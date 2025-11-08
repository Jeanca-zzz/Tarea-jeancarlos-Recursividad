// Ejercicio 2.3: Potencia de un Número (recursivo)
// Autor: (deja tu nombre)
public class Potencia {
    // Calcula base^exponente de forma recursiva. Asume exponente >= 0.
    public static long potencia(int base, int exponente) {
        if (exponente < 0) throw new IllegalArgumentException("exponente debe ser >= 0");
        if (exponente == 0) return 1L;                  // Caso base
        return base * potencia(base, exponente - 1);    // Caso recursivo
    }

    public static void main(String[] args) {
        System.out.println("2^5 = " + potencia(2, 5));   // 32
        System.out.println("3^4 = " + potencia(3, 4));   // 81
    }
}
