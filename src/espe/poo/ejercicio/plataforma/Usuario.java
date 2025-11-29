package espe.poo.ejercicio.plataforma;

import espe.poo.ejercicio.contenido.ContenidoAudiovisual;

import java.util.ArrayList;

/**
 * Representa a un usuario de la plataforma.
 * Esta clase demuestra la relación de Agregación (un Usuario TIENE una lista de favoritos).
 * Contiene errores relacionados con el manejo de arrays que los estudiantes deben corregir.
 */
public class Usuario {
    private String username;
    private String password;

    // --- ¡ERROR Y OPORTUNIDAD DE MEJORA! ---
    // Se usa un array de tamaño fijo. Esto puede causar un error si se agregan más de 5 favoritos.
    // Los estudiantes deben cambiar esto por un ArrayList<ContenidoAudiovisual>
    private final ArrayList<ContenidoAudiovisual> favoritos = new ArrayList<>();


    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Agrega un contenido a la lista de favoritos del usuario.
     * --- ¡BUG! ---
     * 1. Este método no comprueba si el array 'favoritos' está lleno. Si se intenta agregar un 6to favorito,
     *    lanzará una excepción 'ArrayIndexOutOfBoundsException'.
     * 2. No comprueba si el contenido ya ha sido agregado previamente.
     */
    public void agregarFavorito(ContenidoAudiovisual contenido) {

        if(!favoritos.contains(contenido)){
            System.out.println("Agregando '" + contenido.getTitulo() + "' a favoritos de " + username);
            favoritos.add(contenido);

        } else System.out.println("⚠ El contenido '" + contenido.getTitulo() + "' ya está en tus favoritos.");

    }

    private String obtenerFavoritosComoTexto() {
        StringBuilder info = new StringBuilder();

        if (favoritos.isEmpty()) {
            info.append("  - No tienes favoritos aún.\n");
        } else {
            for (ContenidoAudiovisual c : favoritos) {
                info.append("  - ")
                        .append(c.getTitulo())
                        .append(" (")
                        .append(c.getAnio())
                        .append(")\n");
            }
        }

        return info.toString();
    }

    public String mostrarDetallesUsuario() {

        StringBuilder info = new StringBuilder();

        info.append("\n--- Usuario ---\n")
                .append("Username: " + username + "\n")
                .append("Password: " + password + "\n")
                .append("Favoritos:\n")
                .append(obtenerFavoritosComoTexto());

        return info.toString();
    }



    /**
     * Muestra los contenidos favoritos del usuario.
     */
    public void mostrarFavoritos() {
        System.out.println("---- Favoritos de " + username + " ----");
        System.out.print(obtenerFavoritosComoTexto());
        System.out.println("------------------------------------");
    }



}
