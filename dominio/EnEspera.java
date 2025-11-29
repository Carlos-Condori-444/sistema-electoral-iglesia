package Sistema_Votos.dominio;

public class EnEspera implements EstadoEleccion {

    @Override
    public boolean puedeVotar() {
        return false;
    }

    @Override
    public void cerrar(Eleccion e) {
        e.setEstado(new Cerrada());
    }

    @Override
    public String nombre() {
        return "EnEspera";
    }
    
}
