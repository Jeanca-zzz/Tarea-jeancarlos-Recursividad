// Ejercicio 3.4: Verificar Palíndromo (recursivo)
// Autor: (deja tu nombre)
public class Palindromo {
    // Limpia el texto: quita espacios y pasa a minúsculas
    private static String normalizar(String s) {
        return s.replaceAll("\\s+", "").toLowerCase();
    }

    public static boolean esPalindromo(String texto) {
        if (texto == null) return false;
        String t = normalizar(texto);
        return esPalindromoRec(t, 0, t.length() - 1);
    }

    // Revisa recursivamente comparando extremos
    private static boolean esPalindromoRec(String t, int i, int j) {
        if (i >= j) return true;                          // Caso base
        if (t.charAt(i) != t.charAt(j)) return false;
        return esPalindromoRec(t, i + 1, j - 1);          // Caso recursivo
    }

    public static void main(String[] args) {
        System.out.println(esPalindromo("reconocer")); // true
        System.out.println(esPalindromo("casa"));      // false
        System.out.println(esPalindromo("Anita lava la tina")); // true (ignora espacios/caso)
    }
}
