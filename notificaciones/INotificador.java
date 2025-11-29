package Sistema_Votos.notificaciones;

public interface INotificador {
    void enviar(String destino, String mensaje);
}
