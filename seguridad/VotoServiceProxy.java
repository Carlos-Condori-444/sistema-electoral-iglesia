package Sistema_Votos.seguridad;

import Sistema_Votos.dominio.Voto;
import Sistema_Votos.servicio.IVotoService;

public class VotoServiceProxy implements IVotoService{
    private final IVotoService real;

    public VotoServiceProxy(IVotoService real) {
        this.real = real;
    }

    @Override
    public void registrarVoto(String token, Voto voto) {
        if(token==null || token.isBlank()) 
            throw new SecurityException("Token inválido");

        real.registrarVoto(token, voto);
    }
    
}
