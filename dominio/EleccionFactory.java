package Sistema_Votos.dominio;

public class EleccionFactory {
    public static Eleccion crear(String tipo, String id, Ministerio m){
        return switch(tipo){
            case "Primera" -> new EleccionPrimeraVuelta(id,m);
            case "Segunda" -> new EleccionSegundaVuelta(id,m);
            default -> throw new IllegalArgumentException("Tipo de elección no soportado: "+tipo);
        };
    }
}
