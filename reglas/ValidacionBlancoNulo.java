package Sistema_Votos.reglas;

import Sistema_Votos.dominio.Ministerio;
import Sistema_Votos.dominio.Voto;

public class ValidacionBlancoNulo implements IReglaValidacion{

    @Override
    public boolean validar(Voto v, Ministerio m) {
        if(v.esBlanco()||v.esNulo()) 
            return true;
        return !v.getOpciones().isEmpty();
    }
    
}
