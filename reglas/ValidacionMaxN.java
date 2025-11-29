package Sistema_Votos.reglas;

import Sistema_Votos.dominio.Ministerio;
import Sistema_Votos.dominio.Voto;

public class ValidacionMaxN implements IReglaValidacion {

    @Override
    public boolean validar(Voto v, Ministerio m) {
        return v.getOpciones().size() <= m.getMaxSelecciones();
    }
    
}
