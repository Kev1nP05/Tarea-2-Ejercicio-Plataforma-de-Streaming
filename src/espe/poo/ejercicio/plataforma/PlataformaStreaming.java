package espe.poo.ejercicio.plataforma;

import espe.poo.ejercicio.contenido.ContenidoAudiovisual;
import espe.poo.ejercicio.util.ScannerUtils;

import java.util.ArrayList;

/**
 * Clase principal que representa la plataforma de streaming.
 * Demuestra la relación de Composición (la plataforma ESTÁ COMPUESTA por un catálogo y usuarios).
 * Contiene métodos que los estudiantes deben implementar.
 */
public class PlataformaStreaming {
    private final String nombre;
    private ArrayList<ContenidoAudiovisual> catalogo;
    private ArrayList<Usuario> usuarios;

    // --- TAREA CON ARRAY MULTIDIMENSIONAL ---
    // Matriz para registrar qué contenido ha sido visto por qué usuario.
    // La idea es: vistas[id_usuario][id_contenido] = true si lo ha visto.
    // Esto es conceptualmente complejo y requeriría mapear objetos a índices (0, 1, 2...).
    // Una tarea avanzada sería implementar un método que use esta matriz.
    private boolean[][] historialDeVistas;

    public PlataformaStreaming(String nombre) {
        // La inmutabilidad se demuestra aquí: el nombre de la plataforma no puede cambiar.
        this.nombre = nombre;
        // La plataforma se "compone" de estas listas. Si la plataforma se elimina,
        // estas listas también.
        this.catalogo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarContenido(ContenidoAudiovisual contenido) {
        catalogo.add(contenido);
        actualizarHistorial();
    }


    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        actualizarHistorial();

    }

    public void mostrarCatalogo() {
        System.out.println("===== Catálogo de " + nombre + " =====");
        for (ContenidoAudiovisual c : catalogo) {
            // Usa polimorfismo. Llama a toString() de Pelicula o Serie.
            System.out.println("- " + c.toString());
        }
        System.out.println("=======================================");
    }

    /**
     * --- ¡TAREA DE IMPLEMENTACIÓN! ---
     * Los estudiantes deben implementar la lógica de este método.
     * Debe buscar en la lista 'catalogo' y devolver el primer ContenidoAudiovisual
     * cuyo título coincida (ignorando mayúsculas/minúsculas) con el buscado.
     * Si no se encuentra, debe devolver null.
     *
     * @param titulo El título a buscar.
     * @return El ContenidoAudiovisual encontrado o null.
     */
    public ContenidoAudiovisual buscarContenidoPorTitulo(String titulo) {
        System.out.println("Buscando '" + titulo + "'...");

        // TODO: Implementar la lógica de búsqueda aquí.
        // Pista: Recorrer el ArrayList 'catalogo' con un bucle y usar
        // el método equalsIgnoreCase() de la clase String para comparar los títulos.
        // Cambia el método según cómo muestres la info en tu clase
        for (ContenidoAudiovisual c : catalogo) {
            if (c.getTitulo().equalsIgnoreCase(titulo)) {
                return c;
            }
        }

        return null; // Placeholder
    }

    //METODO ADICIONAL PARA SEPARAR LA LOGICA
    public void buscarContenido() {

        String titulo = ScannerUtils.capturarTexto("Ingrese el título a buscar");

        ContenidoAudiovisual encontrado = buscarContenidoPorTitulo(titulo);

        if (encontrado == null) {
            System.out.println("No existe contenido con ese título.");
        } else {
            System.out.println("Contenido encontrado:");
            encontrado.mostrarDetalles();

        }
    }



    /**
     * --- ¡TAREA DE IMPLEMENTACIÓN! ---
     * Los estudiantes deben implementar la lógica de este método.
     * Debe buscar en la lista 'usuarios' y devolver el Usuario cuyo 'username'
     * coincida con el proporcionado.
     * Si no se encuentra, debe devolver null.
     *
     * @param username El nombre de usuario a buscar.
     * @return El Usuario encontrado o null.
     */
    public Usuario buscarUsuarioPorUsername(String username) {
        // TODO: Implementar la lógica de búsqueda de usuario.
        System.out.println("Buscando '" + username + "'...");
        for(Usuario u : usuarios){
            if(u.getUsername().equalsIgnoreCase(username)){
                return u;
            }
        }
        return null;
    }

    public void buscarUsuario() {

        String username = ScannerUtils.capturarTexto("Ingrese el username a buscar");

        Usuario encontrado = buscarUsuarioPorUsername(username);

        if (encontrado == null) {
            System.out.println("No existe un usuario con ese nombre.");
        } else {
            System.out.println("Usuario encontrado:");
            encontrado.mostrarDetallesUsuario();

        }
    }

    private void actualizarHistorial() {
        int totalUsuarios = usuarios.size();
        int totalContenidos = catalogo.size();

        boolean[][] nuevoHistorial = new boolean[totalUsuarios][totalContenidos];


        if (historialDeVistas != null) {
            for (int i = 0; i < historialDeVistas.length; i++) {
                for (int j = 0; j < historialDeVistas[i].length; j++) {
                    nuevoHistorial[i][j] = historialDeVistas[i][j];
                }
            }
        }

        historialDeVistas = nuevoHistorial;
    }

    /**
     * Marca un contenido como visto por un usuario.
     */
    public void marcarComoVisto(Usuario usuario, ContenidoAudiovisual contenido) {
        int idUsuario = usuarios.indexOf(usuario);
        int idContenido = catalogo.indexOf(contenido);

        if (idUsuario == -1 || idContenido == -1) {
            System.out.println("Error: Usuario o contenido no encontrado.");
            return;
        }

        historialDeVistas[idUsuario][idContenido] = true;
        System.out.println(usuario.getUsername() + " ha visto " + contenido.getTitulo());
    }

    public void mostrarHistorialUsuario(Usuario usuario) {
        int idUsuario = usuarios.indexOf(usuario);

        if (idUsuario == -1) {
            System.out.println("Error: Usuario no encontrado.");
            return;
        }

        System.out.println("---- Historial de vistas de " + usuario.getUsername() + " ----");

        boolean tieneVistos = false;

        for (int i = 0; i < catalogo.size(); i++) {
            if (historialDeVistas[idUsuario][i]) {
                System.out.println("- " + catalogo.get(i).getTitulo());
                tieneVistos = true;
            }
        }

        if (!tieneVistos) {
            System.out.println("No ha visto ningún contenido aún.");
        }
    }

    public  void iniciarSesion(){
        System.out.println("\n=== INICIO DE SESIÓN ===");

        String username = ScannerUtils.capturarTexto("Ingrese su username");
        Usuario usuario = buscarUsuarioPorUsername(username);

        if (usuario == null) {
            System.out.println("⚠ No existe un usuario con ese nombre.");
            return;
        }

        System.out.println("✔ Bienvenido, " + usuario.getUsername());

        // --- SUBMENÚ DE USUARIO ---
        int opcionUsuario;
        do {
            System.out.println("\n--- MENÚ DE USUARIO ---");
            System.out.println("1. Ver favoritos");
            System.out.println("2. Agregar favorito");
            System.out.println("3. Ver historial");
            System.out.println("4. Marcar contenido como visto");
            System.out.println("5. Cerrar sesión");

            opcionUsuario = ScannerUtils.capturarNumeroEntero("Elija una opción");

            switch (opcionUsuario) {

                case 1 -> usuario.mostrarFavoritos();
                case 2 -> {
                    String tituloFav = ScannerUtils.capturarTexto("Título del contenido");
                    ContenidoAudiovisual contenidoFav = buscarContenidoPorTitulo(tituloFav);

                    if (contenidoFav == null) {
                        System.out.println("⚠ No existe contenido con ese título.");
                    } else {
                        usuario.agregarFavorito(contenidoFav);
                    }
                }
                case 3 -> mostrarHistorialUsuario(usuario);
                case 4 -> {
                    String tituloVista = ScannerUtils.capturarTexto("Título del contenido visto");
                    ContenidoAudiovisual contenidoVista = buscarContenidoPorTitulo(tituloVista);

                    if (contenidoVista == null) {
                        System.out.println("⚠ No existe contenido con ese título.");
                    } else {
                        marcarComoVisto(usuario, contenidoVista);
                    }
                }
                case 5 -> System.out.println("Sesión cerrada.");
                default -> System.out.println("⚠ Opción inválida.");
            }

        } while (opcionUsuario != 5);
    }


}
