package Sistema_Votos.reglas;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Sistema_Votos.dominio.Voto;

public class ConteoNormal implements IConteoStrategy {

    @Override
    public Resultado contar(List<Voto> votos) {
        Map<String,Integer> c = new HashMap<>();
        for(Voto v: votos){
            if(v.esBlanco()||v.esNulo()) continue;
            for(String op: v.getOpciones()) c.merge(op,1,Integer::sum);
        }
        String g = c.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("SIN_DATOS");
        return new Resultado(g,false);
    }
    
}
