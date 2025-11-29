package Sistema_Votos.dominio;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BallotBox {
    private final Map<String,String> mapaSeguro = new HashMap<>();
    public String generarToken(String idMiembro, int edad){
        String token = UUID.randomUUID().toString() + "-edad" + edad;
        mapaSeguro.put(idMiembro, token);
        return token;
    }
    
    public boolean validarToken(String token){
        return mapaSeguro.containsValue(token);
    }
}
