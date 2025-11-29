package Sistema_Votos.reglas;

import Sistema_Votos.dominio.Ministerio;
import Sistema_Votos.dominio.Voto;

public class ValidacionEdadJNI implements IReglaValidacion {

    @Override
    public boolean validar(Voto v, Ministerio m) {
        if(!"JNI".equalsIgnoreCase(m.getNombre())) 
            return true;

        String t = v.getBallotToken();
        
        int i = t.lastIndexOf("-edad");
        if(i<0) 
            return false;

        int edad = Integer.parseInt(t.substring(i+5));
        
        return edad>=13 && edad<=30;
    }
    
}
