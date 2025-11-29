package Sistema_Votos.proceso;

import java.util.ArrayList;
import java.util.List;

public class ProcesoVotacion {
    private final List<IEventoObserver> obs = new ArrayList<>();
    
    public void attach(IEventoObserver o){
        obs.add(o); 
    }

    public void notifyAllObservers(String e){
        for(IEventoObserver o: obs) o.update(e);
    }
}
