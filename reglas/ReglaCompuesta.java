package Sistema_Votos.reglas;

import java.util.ArrayList;
import java.util.List;

import Sistema_Votos.dominio.Ministerio;
import Sistema_Votos.dominio.Voto;

public class ReglaCompuesta implements IReglaValidacion{
    private final List<IReglaValidacion> reglas = new ArrayList<>();
    
    public ReglaCompuesta agregar(IReglaValidacion r){
        reglas.add(r); return this;
    }

    @Override
    public boolean validar(Voto v, Ministerio m) {
        for(IReglaValidacion r: reglas)
            if(!r.validar(v,m))
                return false;
        return true;
    }
}
