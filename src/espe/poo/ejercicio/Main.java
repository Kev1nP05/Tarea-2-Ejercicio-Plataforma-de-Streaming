package espe.poo.ejercicio;

import espe.poo.ejercicio.contenido.ContenidoAudiovisual;
import espe.poo.ejercicio.contenido.Documental;
import espe.poo.ejercicio.contenido.Pelicula;
import espe.poo.ejercicio.contenido.Serie;
import espe.poo.ejercicio.plataforma.PlataformaStreaming;
import espe.poo.ejercicio.plataforma.Usuario;
import espe.poo.ejercicio.util.ScannerUtils;

import java.util.Scanner;

public class Main {
    // Variable de instancia para la plataforma. Podría ser 'static' si solo hay una.
    private static final PlataformaStreaming plataforma = new PlataformaStreaming("Gemini Pelis");

    public static void main(String[] args) {
        precargarDatos(); // Carga datos de ejemplo para que el programa sea usable.
        mostrarMenuPrincipal();
        ScannerUtils.cerrarScanner(); // Cierra el scanner al salir.
    }

    /**
     * Muestra el menú principal y gestiona la interacción con el usuario.
     */
    public static void mostrarMenuPrincipal() {
        Scanner scanner = ScannerUtils.getScanner();
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n<<<<< Bienvenido a " + plataforma.getNombre() + " >>>>>");
            System.out.println("1. Ver catálogo de contenidos");
            System.out.println("2. Buscar un contenido por título");
            System.out.println("3. Iniciar sesión");
            System.out.println("4. Mostrar total de contenidos creados");
            System.out.println("5. Salir");


            opcion = ScannerUtils.capturarNumeroEntero("Seleccione una opción");

            // --- ¡BUG DE SCANNER! ---
            // Después de leer un número con nextInt(), queda un carácter de nueva línea
            // en el buffer. Si la siguiente lectura es un nextLine(), leerá esa línea vacía
            // y se saltará la entrada del usuario. Los estudiantes deben arreglarlo.
            // Pista: Se puede consumir la línea restante con un `scanner.nextLine();`

            switch (opcion) {
                case 1 -> plataforma.mostrarCatalogo();
                // Tarea: implementar la búsqueda.
                case 2 -> plataforma.buscarContenido();
                //Tarea: implementar la lógica para iniciar sesión
                case 3 -> plataforma.iniciarSesion();
                // Demuestra el uso de un método estático.
                case 4 ->   System.out.println("Total de contenidos instanciados: " + ContenidoAudiovisual.getContadorContenido());

                case 5 -> System.out.println("¡Gracias por usar " + plataforma.getNombre() + "!");

                default -> System.out.println("Opción no válida. Intente de nuevo. (1 a 5)");
            }
        }
    }

    /**
     * Crea objetos de ejemplo y los carga en la plataforma para tener
     * datos con los que probar el programa desde el inicio.
     */

    public static void precargarDatos() {
        System.out.println("Cargando datos iniciales en la memoria...");

        //Peliculas
        ContenidoAudiovisual p1 = new Pelicula("Inception", "Ciencia Ficción", 2010, "Christopher Nolan", 148);
        ContenidoAudiovisual p2 = new Pelicula("The Matrix", "Ciencia Ficción", 1999, "Hermanas Wachowski", 136);
        ContenidoAudiovisual p3 = new Pelicula("Parasite", "Thriller", 2019, "Bong Joon Ho", 132);
        //Series
        ContenidoAudiovisual s1 = new Serie("Breaking Bad", "Drama", 2008, 5, 62);
        ContenidoAudiovisual s2 = new Serie("Game of Thrones", "Fantasía", 2011, 8, 73);
        // Documental
        ContenidoAudiovisual d1 = new Documental("Planeta Tierra", "Naturaleza", 2006, "Ecosistemas del planeta");

        plataforma.agregarContenido(p1);
        plataforma.agregarContenido(p2);
        plataforma.agregarContenido(p3);
        plataforma.agregarContenido(s1);
        plataforma.agregarContenido(s2);
        plataforma.agregarContenido(d1);

        // Usuarios
        Usuario user1 = new Usuario("estudiante", "1234");
        Usuario user2 = new Usuario("profe", "poo");
        plataforma.registrarUsuario(user1);
        plataforma.registrarUsuario(user2);

        // El usuario "profe" ya tiene un favorito para que se pueda probar la funcionalidad.
        // Se agrega directamente el objeto 'p1' que ya fue instanciado.
        user2.agregarFavorito(p1);
    }


    }

