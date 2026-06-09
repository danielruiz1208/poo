package platzi.play.contenido;

import java.time.LocalDate;

public class Pelicula {
    private String titulo;
    private String descripcion;
    private int duracion;
    private String genero;
    private LocalDate fehcaEstreno;
    private double calificacion;
    private boolean disponible;

    public Pelicula(String titulo, int duracion, String genero){
        this.titulo=titulo;
        this.duracion = duracion;
        this.genero=genero;
        this.fehcaEstreno = LocalDate.now();
        this.disponible=true;
    }

    public Pelicula(String titulo, int duracion, String genero, double calificacion) {
        this(titulo, duracion, genero);
        this.calificar(calificacion);
    }

    private void fec() {
    }

    public void reproducir(){
        System.out.println("Reprouciendo"+titulo);
    }
    public String obtenerFichaTecnica(){
        return titulo +"(" + fehcaEstreno.getYear() +")\n"+
                "Genero: "+ genero +"\n"+
                "Calificacion " + calificacion+ "/5";
    }
    public void calificar (double calificacion){
        if(calificacion>=0 && calificacion<=5){
            this.calificacion=calificacion;
        }
    }
    public boolean esPopular(){
        return calificacion>=4;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getDuracion() {
        return duracion;
    }

    public String getGenero() {
        return genero;
    }

    public LocalDate getFehcaEstreno() {
        return fehcaEstreno;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public boolean isDisponible() {
        return disponible;
    }
}
