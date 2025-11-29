package espe.poo.ejercicio.contenido;

public class Documental extends  ContenidoAudiovisual {

    private String tema;
    private static final String TIPO_CONTENIDO = "Documental - ";

    public Documental(String titulo, String genero, int anio, String tema) {
        super(titulo, genero, anio);
        this.tema = tema;
    }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- " + TIPO_CONTENIDO  + getTitulo() + " ---");
        System.out.println("Titulo:  " + getTitulo());
        System.out.println("Género: " + getGenero());
        System.out.println("Año: " + getAnio());
        System.out.println("Tema: " + tema);

    }

    @Override
    public String toString() {
        return TIPO_CONTENIDO + super.toString() + ", Tema: " + tema;
    }


}
