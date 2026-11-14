public class AlertaConsola implements Alerta {
    @Override
    public void enviarAlerta(String mensaje){
        System.out.println("[CONSOLA DEL SISTEMA] Alerta crítica: " +mensaje);
    }
}