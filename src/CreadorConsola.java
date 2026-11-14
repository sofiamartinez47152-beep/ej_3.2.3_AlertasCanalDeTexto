public class CreadorConsola extends CreadorAlerta {
    @Override
    public Alerta crearAlerta(){
        return new AlertaConsola(); //Fábrica especializada en crear alertas de consola
    }
}
