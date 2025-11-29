package Sistema_Votos.proceso;

import Sistema_Votos.notificaciones.INotificador;

public class AuditoriaObserver implements IEventoObserver{
    private final INotificador canal;
    private final String destino;

    public AuditoriaObserver(INotificador c, String d){
        canal=c; destino=d; 
    }

    @Override
    public void update(String e) {
        canal.enviar(destino, "[AUDITORIA] " + e);
    }
    
}
