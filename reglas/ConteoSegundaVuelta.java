package Sistema_Votos.reglas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import Sistema_Votos.dominio.Voto;

public class ConteoSegundaVuelta implements IConteoStrategy {
    private final int cupos;
    
    public ConteoSegundaVuelta(int cupos){
        this.cupos=cupos;
    }

    @Override
    public Resultado contar(List<Voto> votos) {
        Map<String,Integer> c = new HashMap<>();
        for(Voto v: votos){
            if(v.esBlanco()||v.esNulo()) continue;
            for(String op: v.getOpciones()) c.merge(op,1,Integer::sum);
        }

        List<Map.Entry<String,Integer>> ord = new ArrayList<>(c.entrySet());

        ord.sort((a,b)->b.getValue()-a.getValue());

        if(ord.size()<=cupos)
            return new Resultado("NO_CUBRE_CUPOS", false);

        boolean empate = Objects.equals(ord.get(cupos-1).getValue(), ord.get(cupos).getValue());

        String ganador = ord.isEmpty()? "SIN_DATOS" : ord.get(0).getKey();
        
        return new Resultado(ganador, empate);
    }
    
}
