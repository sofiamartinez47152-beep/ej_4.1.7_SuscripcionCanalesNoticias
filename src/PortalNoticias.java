import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Actúa como gestor de eventos filtrando los suscriptores por categoría
public class PortalNoticias{
    //Uso un Map donde la clave es la categoría (ej: "Deportes") y el valor es la lista de suscriptores de ese tema
    private Map<String, List<SuscriptorNoticias>> suscriptoresPorCategoria;

    public PortalNoticias(){
        this.suscriptoresPorCategoria = new HashMap<>();
    }
    public void suscribir(String categoria, SuscriptorNoticias suscriptor){
        //Si es la primera vez que alguien se suscribe a esta categoría, creo la lista
        if(!suscriptoresPorCategoria.containsKey(categoria)){
            suscriptoresPorCategoria.put(categoria, new ArrayList<>());
        }
        List<SuscriptorNoticias> lista = suscriptoresPorCategoria.get(categoria);
        //Condición para evitar que un usuario se suscriba dos veces a la misma categoría
        if(!lista.contains(suscriptor)){
            lista.add(suscriptor);
        }
    }
    public void desuscribir(String categoria, SuscriptorNoticias suscriptor){
        //Si la categoría existe, saco al usuario de esa lista
        if(suscriptoresPorCategoria.containsKey(categoria)){
            suscriptoresPorCategoria.get(categoria).remove(suscriptor);
        }
    }
    public void publicarNoticia(Noticia noticia){
        String categoria = noticia.getCategoria();
        System.out.println("\n[Portal] Nueva publicación en " +categoria+ ": " +noticia.getTitulo());
        //Busco solo la lista de usuarios que siguen esta categoría puntual
        List<SuscriptorNoticias> lista = suscriptoresPorCategoria.get(categoria);
        if(lista != null){
            for(SuscriptorNoticias suscriptor : lista){
                suscriptor.actualizar(noticia);
            }
        }
    }
}