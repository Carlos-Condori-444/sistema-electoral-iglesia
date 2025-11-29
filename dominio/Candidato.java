package Sistema_Votos.dominio;

public class Candidato {
    private final String id, nombreCompleto, idMinisterio;

    public Candidato(String id, String nombreCompleto, String idMinisterio) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.idMinisterio = idMinisterio;
    }

    public String getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getIdMinisterio() {
        return idMinisterio;
    }

    @Override
    public String toString() {
        return id + " - " + nombreCompleto;
    }
    
}
