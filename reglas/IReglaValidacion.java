package Sistema_Votos.reglas;

import Sistema_Votos.dominio.Ministerio;
import Sistema_Votos.dominio.Voto;

public interface IReglaValidacion {
    boolean validar(Voto v, Ministerio m);
}
