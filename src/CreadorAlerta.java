public abstract class CreadorAlerta {
    public abstract Alerta crearAlerta(); //Metodo fábrica: Las subclases deciden qué canal instancia
    //Lógica de negocio central que procesa el monitoreo de servidores
    public void procesarMonitoreo(String mensaje){
        System.out.println("Verificando métricas del servidor...");
        Alerta alerta = crearAlerta(); //Pide el alertador a la fábrica correspondiente
        alerta.enviarAlerta(mensaje); //Usa el canal de forma genérica
    }
}