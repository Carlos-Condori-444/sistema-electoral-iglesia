package Sistema_Votos.proceso;

import Sistema_Votos.notificaciones.INotificador;

public class JuradoObserver implements IEventoObserver {
    private final INotificador canal;
    private final String destino;

    public JuradoObserver(INotificador c, String d){
        canal=c; destino=d;
    }

    @Override
    public void update(String e) {
        canal.enviar(destino, "[JURADO] " + e);
    }
    
}
