// Ejercicio 3.2: Invertir una Cadena (recursivo)
// Autor: (deja tu nombre)
public class InvertirCadena {
    // Invierte el texto usando recursividad.
    public static String invertirCadena(String texto) {
        if (texto == null) return null;
        int len = texto.length();
        if (len <= 1) return texto;                      // Caso base
        // último carácter + invertir(resto)
        return texto.charAt(len - 1) + invertirCadena(texto.substring(0, len - 1));
    }

    public static void main(String[] args) {
        System.out.println(invertirCadena("HOLA"));       // ALOH
        System.out.println(invertirCadena("recursivo"));  // oivsrucre
    }
}
