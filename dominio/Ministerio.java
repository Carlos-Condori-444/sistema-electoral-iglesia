package Sistema_Votos.dominio;

public class Ministerio {
    private final String id, nombre;
    private final int maxSelecciones;
    private final boolean habilitaBlancoNulo;
    
    public Ministerio(String id, String nombre, int maxSelecciones, boolean habilitaBlancoNulo) {
        this.id = id;
        this.nombre = nombre;
        this.maxSelecciones = maxSelecciones;
        this.habilitaBlancoNulo = habilitaBlancoNulo;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getMaxSelecciones() {
        return maxSelecciones;
    }

    public boolean HabilitaBlancoNulo() {
        return habilitaBlancoNulo;
    }

    @Override
    public String toString() {
        return nombre + " (max " + maxSelecciones + ")";
    }
    
}
