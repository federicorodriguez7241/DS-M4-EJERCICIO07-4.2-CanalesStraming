public class Video {
    private final String idCanal;
    private final String nombreCreador;
    private final String titulo;
    private final int duracionMinutos;

    public Video(String idCanal, String nombreCreador, String titulo, int duracionMinutos) {
        this.idCanal = idCanal;
        this.nombreCreador = nombreCreador;
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
    }

    public String getIdCanal() { return idCanal; }
    public String getNombreCreador() { return nombreCreador; }
    public String getTitulo() { return titulo; }
    public int getDuracionMinutos() { return duracionMinutos; }

    @Override
    public String toString() {
        return "[" + idCanal.toUpperCase() + " - " + nombreCreador + "] '" + titulo + "' (" + duracionMinutos + " min)";
    }
}