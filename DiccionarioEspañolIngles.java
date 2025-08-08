import java.util.HashMap;
import java.util.Scanner;
import java.util.Random;

public class DiccionarioEspañolIngles {
    public static void main(String[] args) {
        // Crear el diccionario Español-Inglés usando HashMap
        HashMap<String, String> diccionario = new HashMap<String, String>();

        // Agregar 20 palabras
        diccionario.put("murciélago", "bat");
        diccionario.put("gaviota", "seagull");
        diccionario.put("reloj", "clock");
        diccionario.put("montaña", "mountain");
        diccionario.put("cascada", "waterfall");
        diccionario.put("espejo", "mirror");
        diccionario.put("carretera", "highway");
        diccionario.put("ventilador", "fan");
        diccionario.put("escalera", "stairs");
        diccionario.put("desierto", "desert");
        diccionario.put("biblioteca", "library");
        diccionario.put("muralla", "wall");
        diccionario.put("alfombra", "carpet");
        diccionario.put("globo", "balloon");
        diccionario.put("trompeta", "trumpet");
        diccionario.put("farola", "streetlight");
        diccionario.put("castillo", "castle");
        diccionario.put("aguacate", "avocado");
        diccionario.put("nube", "cloud");
        diccionario.put("oceano", "ocean");

        // Convertir las claves del diccionario (palabras en español) a un arreglo
        String[] palabrasEspañol = new String[diccionario.size()];
        int i = 0;
        for (String palabra : diccionario.keySet()) {
            palabrasEspañol[i] = palabra;
            i++;
        }

        // Crear un objeto Random para elegir palabras al azar
        Random random = new Random();

        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;

        System.out.println("Traduce las siguientes palabras al inglés:");

        // Repetir 5 veces para pedir traducción de 5 palabras
        for (int j = 0; j < 5; j++) {
            // Elegir un índice aleatorio para seleccionar palabra en español
            int indice = random.nextInt(palabrasEspañol.length);
            String palabra = palabrasEspañol[indice];

            // Preguntar al usuario la traducción
            System.out.print("Palabra en español: " + palabra + " → ");
            String respuesta = scanner.nextLine().trim().toLowerCase();

            // Obtener la traducción correcta del diccionario
            String traduccionCorrecta = diccionario.get(palabra).toLowerCase();

            // Comparar respuesta con traducción correcta
            if (respuesta.equals(traduccionCorrecta)) {
                System.out.println("¡Correcto!");
                correctas++;
            } else {
                System.out.println("Incorrecto. La traducción correcta es: " + traduccionCorrecta);
                incorrectas++;
            }
        }

        // Mostrar resultados finales
        System.out.println("\nResultados:");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);

        scanner.close();
    }
}
