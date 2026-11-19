public class Main {
    public static void main(String[] args) {
        PortalNoticias portal = new PortalNoticias();
        //Creo los lectores
        SuscriptorNoticias ana = new Lector("Ana");
        SuscriptorNoticias juan = new Lector("Juan");
        SuscriptorNoticias sofia = new Lector("Sofía");
        //Suscribo a cada uno a las categorías que le interesan
        portal.suscribir("Tecnología", ana);
        portal.suscribir("Tecnología", sofia);
        portal.suscribir("Deportes", juan);
        portal.suscribir("Economía", ana);
        portal.suscribir("Economía", juan);
        //Publico noticias en distintas categorías
        //Esta solo le tiene que llegar a Ana y Sofía
        portal.publicarNoticia(new Noticia("Nuevo procesador cuántico", "Tecnología", "Presentan un chip más rápido."));
        //Esta solo le llega a Juan
        portal.publicarNoticia(new Noticia("Final del torneo", "Deportes", "El partido se juega el domingo."));
        //Ana se desuscribe de Economía
        portal.desuscribir("Economía", ana);
        //Esta ahora solo le llega a Juan
        portal.publicarNoticia(new Noticia("Cierre de mercados", "Economía", "Las acciones cerraron en alza."));
    }
}