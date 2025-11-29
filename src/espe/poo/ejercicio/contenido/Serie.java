package espe.poo.ejercicio.contenido;

/**
 * Representa una Serie de TV. Hereda de ContenidoAudiovisual.
 * Su existencia permite trabajar con polimorfismo (tratar Peliculas y Series
 * como instancias de ContenidoAudiovisual).
 */
public class Serie extends ContenidoAudiovisual {

    private int numeroTemporadas;
    private int episodiosPorTemporada;

    public static final String TIPO_CONTENIDO = "Serie - ";

    public Serie(String titulo, String genero, int anio, int numeroTemporadas, int episodiosPorTemporada) {
        super(titulo, genero, anio);
        this.numeroTemporadas = numeroTemporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(int numeroTemporadas) {
        this.numeroTemporadas = numeroTemporadas;
    }

    public int getEpisodiosPorTemporada() {
        return episodiosPorTemporada;
    }

    public void setEpisodiosPorTemporada(int episodiosPorTemporada) {
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- " + TIPO_CONTENIDO  + getTitulo() + " ---");
        System.out.println("Año: " + getAnio());
        System.out.println("Género: " + getGenero());
        System.out.println("Temporadas: " + numeroTemporadas);
        System.out.println("Total de episodios aprox.: " + (numeroTemporadas * episodiosPorTemporada));
    }

    @Override
    public String toString() {

        return TIPO_CONTENIDO + super.toString() + ",  Numero Temporadas: "
        + numeroTemporadas + ", Episodios por temporada: " + episodiosPorTemporada;
    }
}
