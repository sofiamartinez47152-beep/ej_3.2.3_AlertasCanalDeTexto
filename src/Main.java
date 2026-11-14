public class Main {
    public static void main(String[] args) {
        System.out.println("\nMonitoreo: Enviando alerta a Consola...");
        CreadorAlerta sistemaConsola = new CreadorConsola();
        sistemaConsola.procesarMonitoreo("Uso de CPU superó el 90%.");

        System.out.println("\nMonitoreo: Enviando alerta a Archivo de Registro...");
        CreadorAlerta sistemaArchivo = new CreadorArchivo();
        sistemaArchivo.procesarMonitoreo("Error de lectura en el disco secundario.");
    }
}