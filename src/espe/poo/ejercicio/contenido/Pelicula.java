package espe.poo.ejercicio.contenido;


/**
 * Representa una Película. Hereda de ContenidoAudiovisual.
 * Contiene un error de encapsulamiento que debe ser corregido.
 */
public class Pelicula extends ContenidoAudiovisual {

    // --- ¡ERROR DE ENCAPSULAMIENTO! ---
    // Este atributo no debería ser público. Los estudiantes deben cambiarlo a 'prívate'
    // y crear los métodos get/set correspondientes.
    private String director;
    private int duracionMinutos;

    // Constante para representar el tipo de contenido.
    public static final String TIPO_CONTENIDO = "Película - ";

    public Pelicula(String titulo, String genero, int anio, String director, int duracionMinutos) {
        super(titulo, genero, anio);
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    /**
     * Implementación del método abstracto de la clase padre.
     * LISTOOO
     */
    @Override
    public void mostrarDetalles() {
        System.out.println("--- " + TIPO_CONTENIDO  + getTitulo() + " ---");
        System.out.println("Titulo:  " + getTitulo());
        System.out.println("Género: " + getGenero());
        System.out.println("Año: " + getAnio());
        System.out.println("Director: " + director);
        System.out.println("Duración: " + duracionMinutos + " minutos");
    }

    /**
     * Los estudiantes deben sobrescribir este método para que muestre
     * información más útil del objeto.
     * LISTOOOO
     */
    @Override
    public String toString() {
        return TIPO_CONTENIDO + super.toString()
        + ", Director: " + director + ", DuracionMinutos: " + duracionMinutos;
    }

    //GETTERS AND SETTERS
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        while (true){
            try {
                if(duracionMinutos < 0 || duracionMinutos > 180){
                    throw new IllegalArgumentException("No puede durar mas de 180 minutos una pelicula");
                }
                this.duracionMinutos = duracionMinutos;
                break;
            }catch (IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }

        }

    }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
}
