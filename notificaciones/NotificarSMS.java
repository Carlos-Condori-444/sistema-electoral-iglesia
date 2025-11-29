package Sistema_Votos.notificaciones;

public class NotificarSMS implements INotificador {

    @Override
    public void enviar(String d, String m) {
        System.out.println("[SMS a " + d + "] " + m);
    }
    
}
