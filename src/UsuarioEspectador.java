import java.util.ArrayList;
import java.util.List;

public class UsuarioEspectador implements Observador {
    private final String nombreUsuario;
    private final List<Video> alertasRecibidas;

    public UsuarioEspectador(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
        this.alertasRecibidas = new ArrayList<>();
    }

    public String getNombreUsuario() { return nombreUsuario; }
    public int getTotalAlertas() { return alertasRecibidas.size(); }

    @Override
    public void actualizar(Video video) {
        alertasRecibidas.add(video);
        System.out.println("[Alerta Emergente - @" + nombreUsuario + "] " + video.getNombreCreador()
                + " subio: '" + video.getTitulo() + "' (" + video.getDuracionMinutos() + " min).");
    }
}