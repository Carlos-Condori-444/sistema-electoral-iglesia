package Sistema_Votos.servicio;

import Sistema_Votos.dominio.Voto;

public interface IVotoService {
    void registrarVoto(String ballotToken, Voto voto);
}
