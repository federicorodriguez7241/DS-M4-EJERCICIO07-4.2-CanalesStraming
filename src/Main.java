public class Main {
    public static void main(String[] args) {

        PlataformaStreaming plataforma = new PlataformaStreaming("StreamPlus");

        // instanciamos usuarios y un receptor movil
        Observador mateo = new UsuarioEspectador("mateo_dev");
        Observador camila = new UsuarioEspectador("camila_99");
        Observador tomas = new UsuarioEspectador("tomas_gamer");
        Observador movilMateo = new NotificadorAppMovil("Android de Mateo");

        // suscripciones selectivas por identificador de canal
        plataforma.suscribir("CH-JAVA", mateo);
        plataforma.suscribir("CH-JAVA", movilMateo);
        plataforma.suscribir("CH-JAVA", camila);

        plataforma.suscribir("CH-GAMING", tomas);
        plataforma.suscribir("CH-GAMING", camila);

        // 1. Publicacion en CH-JAVA: solo reciben alerta Mateo, su movil y Camila (Tomas no)
        plataforma.publicarVideo(new Video(
                "CH-JAVA",
                "Codigo Abierto",
                "Patrones de Diseno en Java desde cero",
                24
        ));

        // 2. Publicacion en CH-GAMING: solo reciben alerta Tomas y Camila (Mateo no)
        plataforma.publicarVideo(new Video(
                "CH-GAMING",
                "PixelArena",
                "Analisis completo del nuevo torneo competitivo",
                18
        ));

        // 3. Camila cancela su suscripcion a CH-JAVA antes de un nuevo video
        System.out.println("\n--- Camila cancela su suscripcion al canal CH-JAVA ---");
        plataforma.desuscribir("CH-JAVA", camila);

        plataforma.publicarVideo(new Video(
                "CH-JAVA",
                "Codigo Abierto",
                "Arquitectura limpia y principios SOLID",
                32
        ));
    }
}