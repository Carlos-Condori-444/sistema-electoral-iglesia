package Sistema_Votos.dominio;

public class Cerrada implements EstadoEleccion {

    @Override
    public boolean puedeVotar() {
        return false;
    }

    @Override
    public void cerrar(Eleccion e) {
        
    }

    @Override
    public String nombre() {
        return "Cerrada";
    }
    
}
