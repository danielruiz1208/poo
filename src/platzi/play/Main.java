package platzi.play;

import platzi.play.contenido.Pelicula;
import platzi.play.plataforma.Plataforma;
import platzi.play.plataforma.Usuario;
import platzi.play.util.ScannerUtils;

import java.sql.SQLOutput;


public class Main {
    public static final String NOMBRE_PLATAFORMA = "PLATZI PLAY";
    public static final String VERSION = "1.0.0";
    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        System.out.println(NOMBRE_PLATAFORMA + "v"+VERSION);

        String nombre = ScannerUtils.capturarTexto("Nombre del contenido");
        String genero = ScannerUtils.capturarTexto("Genero del contenido");
        int duracion = ScannerUtils.CapturarNumero("Duracion del conteido");
        double calificacion = ScannerUtils.capturarDecimal("Calificacion del contenido");

        Pelicula pelicula = new Pelicula(nombre, duracion, genero,calificacion);

        plataforma.agregar(pelicula);
        System.out.println("Numero de elementos en la platfora: "+plataforma.getContenido().size()Harry );



        System.out.println(pelicula.obtenerFichaTecnica());


        Usuario usuario = new Usuario("juan", "juan@platzi.com");

         usuario.ver(pelicula);
    }
}
