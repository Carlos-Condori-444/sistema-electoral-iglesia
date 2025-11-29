package Sistema_Votos.dominio;

import java.util.ArrayList;
import java.util.List;

import Sistema_Votos.reglas.IConteoStrategy;
import Sistema_Votos.reglas.IReglaValidacion;

public class Eleccion {
    protected final String id; protected final Ministerio ministerio;
    protected IConteoStrategy conteo; protected IReglaValidacion regla;
    protected final List<Voto> votos = new ArrayList<>();
    protected EstadoEleccion estado = new EnEspera();
    
    public Eleccion(String id, Ministerio m) {
        this.id = id;
        this.ministerio = m;
    }

    public void setEstrategiaConteo(IConteoStrategy c) {
        this.conteo = c;
    }

    public void setRegla(IReglaValidacion r) {
        this.regla = r;
    }

    public void setEstado(EstadoEleccion e) {
        this.estado = e;
    }

    public String getId() {
        return id;
    }

    public Ministerio getMinisterio() {
        return ministerio;
    }

    public EstadoEleccion getEstado() {
        return estado;
    }

    public boolean emitirVoto(Voto v){
        if(!estado.puedeVotar()) return false;
        if(regla!=null && !regla.validar(v, ministerio)) return false;
        votos.add(v); return true;
    }

    public IConteoStrategy.Resultado contar(){
        return conteo.contar(votos);
    }
    
    public String resumenResultados(){
        var r = contar();
        return "Elección "+ministerio.getNombre()+" | votos="+votos.size()+" | ganador="+r.ganador()
               + (r.requiereSegundaVuelta()? " (requiere 2da vuelta)": "");
    }
    
}
