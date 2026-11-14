public class CreadorArchivo extends CreadorAlerta {
    @Override
    public Alerta crearAlerta(){
        return new AlertaArchivo(); //Fábrica especializada en crear alertas de archivo
    }
}