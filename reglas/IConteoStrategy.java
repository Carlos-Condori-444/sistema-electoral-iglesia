package Sistema_Votos.reglas;

import java.util.List;

import Sistema_Votos.dominio.Voto;

public interface IConteoStrategy {
    record Resultado(String ganador, boolean requiereSegundaVuelta){}
    Resultado contar(List<Voto> votos);
}
