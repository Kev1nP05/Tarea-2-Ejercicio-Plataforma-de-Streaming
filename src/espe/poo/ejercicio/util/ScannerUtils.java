package espe.poo.ejercicio.util;

import java.util.Scanner;

/**
 * Clase de utilidad para manejar la entrada de datos.
 * El uso de una única instancia de Scanner puede ayudar a prevenir
 * problemas comunes con el flujo de entrada.
 */
public class ScannerUtils {
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Retorna la instancia única del Scanner.
     * @return la instancia de Scanner.
     */
    public static Scanner getScanner() {return SCANNER; }

    /**
     * Cierra el Scanner. Debe ser llamado al final del programa.
     */
    public static void cerrarScanner() {
        SCANNER.close();
    }

    public static boolean  SoloTexto (String texto){
        return texto !=null && !texto.isEmpty() && texto.matches("[a-zA-Z ]+");
    }

    public static String capturarTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            String textoCapturado = SCANNER.nextLine();
            if (!SoloTexto(textoCapturado)) {
                System.out.println("Error: solo se permiten letras y no puede estar vacío");
            } else {
                return textoCapturado;
            }
        }
    }

    public static int capturarNumeroEntero(String texto) {
        while(true) {
            try {
                System.out.print(texto + ": ");
                return Integer.parseInt(SCANNER.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: solo puede ingresar enteros");
            }
        }
    }



}
