public class Lector implements SuscriptorNoticias{
    private String nombre;
    public Lector(String nombre){
        this.nombre = nombre;
    }
    @Override
    public void actualizar(Noticia noticia){
        //Muestra el aviso en la bandeja del usuario usando los datos del objeto Noticia
        System.out.println("Bandeja de " +nombre+ " - [" +noticia.getCategoria()+ "] " +noticia.getTitulo()+ ": " +noticia.getContenido());
    }
}