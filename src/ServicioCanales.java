public interface ServicioCanales {
    void suscribir(String idCanal, Observador observador);
    void desuscribir(String idCanal, Observador observador);
    void notificar(Video video);
}