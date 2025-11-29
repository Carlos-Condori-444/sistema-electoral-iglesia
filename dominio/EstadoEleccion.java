package Sistema_Votos.dominio;

public interface EstadoEleccion {
    boolean puedeVotar();
    void cerrar(Eleccion e);
    String nombre();

}
