package espe.poo.ejercicio.contenido;

/**
 * Clase abstracta que representa una pieza de contenido audiovisual en la plataforma.
 * Sirve como base para clases más específicas como Pelicula, Serie, Documental, etc.
 * Demuestra el principio de Abstracción.
 */
public abstract class ContenidoAudiovisual {
    private String titulo;
    private String genero;
    private int anio;

    // Un contador estático para saber cuántas piezas de contenido se han instanciado.
    private static int contadorContenido = 0;

    public ContenidoAudiovisual(String titulo, String genero, int anio) {
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
        contadorContenido++; // Incrementa el contador cada vez que se crea un objeto.
    }

    // --- Getters y Setters ---
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    /**
     * Método estático para obtener el número total de contenidos creados.
     */
    public static int getContadorContenido() {
        return contadorContenido;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo + ", Genero: " + genero + ", Anio: " + anio;
    }


    /**
     * Método abstracto que las clases hijas deberán implementar.
     * Deberá mostrar los detalles específicos de ese tipo de contenido.
     */
    public abstract void mostrarDetalles();
}
