//Clase simple para representar el artículo que se va a enviar a los lectores
public class Noticia{
    private String titulo;
    private String categoria;
    private String contenido;

    public Noticia(String titulo, String categoria, String contenido){
        this.titulo = titulo;
        this.categoria = categoria;
        this.contenido = contenido;
    }
    public String getTitulo(){
        return titulo;
    }
    public String getCategoria(){
        return categoria;
    }
    public String getContenido(){
        return contenido;
    }
}