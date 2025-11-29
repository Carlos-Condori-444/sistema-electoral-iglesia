package Sistema_Votos.dominio;

import java.time.Instant;
import java.util.List;

public class Voto {
    private final String idEleccion;
    private final String ballotToken;
    private final List<String> opciones;
    private final boolean esNulo, esBlanco;
    private final Instant timestamp = Instant.now();
    
    public Voto(String idEleccion, String ballotToken, List<String> opciones, boolean esNulo, boolean esBlanco) {
        this.idEleccion = idEleccion;
        this.ballotToken = ballotToken;
        this.opciones = opciones;
        this.esNulo = esNulo;
        this.esBlanco = esBlanco;
    }

    public String getIdEleccion() {
        return idEleccion;
    }

    public String getBallotToken() {
        return ballotToken;
    }

    public List<String> getOpciones() {
        return opciones;
    }

    public boolean esNulo() {
        return esNulo;
    }

    public boolean esBlanco() {
        return esBlanco;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

}
