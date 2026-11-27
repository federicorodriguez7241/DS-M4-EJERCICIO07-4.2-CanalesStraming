public class NotificadorAppMovil implements Observador {
    private final String dispositivo;

    public NotificadorAppMovil(String dispositivo) {
        this.dispositivo = dispositivo;
    }

    @Override
    public void actualizar(Video video) {
        System.out.println("[Notificacion Push - " + dispositivo + "] Nuevo contenido disponible en canal "
                + video.getIdCanal().toUpperCase() + ": '" + video.getTitulo() + "'.");
    }
}