package Sistema_Votos.notificaciones;

public class NotificarCorreo implements INotificador{

    @Override
    public void enviar(String d, String m) {
        System.out.println("[EMAIL a " + d + "] " + m);
    }
    
}
