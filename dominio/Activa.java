package Sistema_Votos.dominio;

public class Activa implements EstadoEleccion {

    @Override
    public boolean puedeVotar() {
        return true;
    }

    @Override
    public void cerrar(Eleccion e) {
        e.setEstado(new Cerrada());
    }

    @Override
    public String nombre() {
        return "Activa";
    }
    
}
