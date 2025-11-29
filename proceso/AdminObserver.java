package Sistema_Votos.proceso;

import Sistema_Votos.notificaciones.INotificador;

public class AdminObserver implements IEventoObserver{
    private final INotificador canal;
    private final String destino;

    public AdminObserver(INotificador c, String d){
        this.canal=c; this.destino=d;
    }
    
    @Override
    public void update(String e) {
        canal.enviar(destino, "[ADMIN] " + e);
    }
    
}
