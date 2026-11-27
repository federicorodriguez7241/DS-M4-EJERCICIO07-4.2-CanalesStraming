import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlataformaStreaming implements ServicioCanales {
    private final String nombrePlataforma;
    private final Map<String, List<Observador>> seguidoresPorCanal;

    public PlataformaStreaming(String nombrePlataforma) {
        this.nombrePlataforma = nombrePlataforma;
        this.seguidoresPorCanal = new HashMap<>();
    }

    @Override
    public void suscribir(String idCanal, Observador observador) {
        if (idCanal == null || idCanal.trim().isEmpty() || observador == null) {
            return;
        }
        String claveCanal = idCanal.trim().toUpperCase();
        seguidoresPorCanal.putIfAbsent(claveCanal, new ArrayList<>());

        List<Observador> seguidores = seguidoresPorCanal.get(claveCanal);
        if (!seguidores.contains(observador)) {
            seguidores.add(observador);
        }
    }

    @Override
    public void desuscribir(String idCanal, Observador observador) {
        if (idCanal == null || idCanal.trim().isEmpty() || observador == null) {
            return;
        }
        String claveCanal = idCanal.trim().toUpperCase();
        List<Observador> seguidores = seguidoresPorCanal.get(claveCanal);
        if (seguidores != null) {
            seguidores.remove(observador);
        }
    }

    @Override
    public void notificar(Video video) {
        String claveCanal = video.getIdCanal().trim().toUpperCase();
        List<Observador> seguidores = seguidoresPorCanal.get(claveCanal);

        if (seguidores == null || seguidores.isEmpty()) {
            System.out.println("-> El canal " + claveCanal + " no tiene suscriptores activos para notificar.");
            return;
        }

        List<Observador> copiaSegura = new ArrayList<>(seguidores);
        for (Observador seguidor : copiaSegura) {
            seguidor.actualizar(video);
        }
    }

    public void publicarVideo(Video video) {
        if (video == null || video.getIdCanal() == null) {
            return;
        }
        System.out.println("\n[" + nombrePlataforma + "] Nuevo video subido -> " + video.toString());
        notificar(video);
    }
}