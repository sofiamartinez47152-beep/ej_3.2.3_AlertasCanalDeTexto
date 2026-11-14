public class AlertaArchivo implements Alerta {
    @Override
    public void enviarAlerta(String mensaje){
        System.out.println("[ARCHIVO DE REGISTRO] Guardando en 'log.txt' -> Alerta: " +mensaje);
    }
}