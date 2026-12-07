import java.util.List;
import java.util.ArrayList;

public class Catalogo{
    protected static List<Item> catalogoArmas = null ;
    protected static List<Item> catalogoConsumibles = null ;
    protected static List<Item> catalogoArmaduras = null ;
    protected static List<Item> catalogo = null ;

    public static List<Item> getCatalogo(){
        if(catalogo ==null){
            catalogo = new ArrayList<>() ;
            cargarItems() ;
        }
        return catalogo ;
    }
    
    public static List<Item> getCatalogoArmas(){
        if(catalogoArmas == null){
            catalogoArmas = new ArrayList<>() ;
            cargarArmas() ;
        }
        return catalogoArmas ;
    }

    public static List<Item> getCatalogoConsumibles(){
        if(catalogoConsumibles == null){
            catalogoConsumibles = new ArrayList<>() ;
            cargarConsumibles() ;
        }
        return catalogoConsumibles ;
    }

    public static List<Item> getCatalogoArmaduras(){
        if(catalogoArmaduras == null){
            catalogoArmaduras = new ArrayList<>() ;
            cargarArmaduras() ;
        }
        return catalogoArmaduras ;
    }
    

    private static void cargarItems() {
        // ===== ARMAS =====
        // Comunes
        catalogo.add(new Arma("Hoja bond", "Corta como un papel... y duele igual", 0, Rareza.COMUN, 2.0 , 3.0 ));
        catalogo.add(new Arma("Lápiz", "Mina 2B, punta de guerra", 0, Rareza.COMUN, 2.0, 5.0));
        catalogo.add(new Arma("Regla", "Metálica y sin piedad", 0, Rareza.COMUN, 5.0, 7.0));
        catalogo.add(new Arma("Plumón de pizarra", "Deja marca, literalmente", 0, Rareza.COMUN, 4.0, 6.0));

        // Raras
        catalogo.add(new Arma("Calculadora", "Potencia exámenes y golpes", 0, Rareza.RARO, 35.0, 22.0));
        catalogo.add(new Arma("Mochila FC", "Pesa más que tus problemas", 0, Rareza.RARO, 40.0, 28.0));

        // Épicas
        catalogo.add(new Arma("Hacha", "El arma definitiva del ciclo eterno", 0, Rareza.EPICO, 120.0, 55.0));
        catalogo.add(new Arma("Planchita", "Intimida a cualquier enemigo", 0, Rareza.EPICO, 100.0, 65.0));

        // Legendarias
        catalogo.add(new Arma("Laptop", "Compila y aplasta", 0, Rareza.LEGENDARIO, 300.0, 110.0));

        // ===== CONSUMIBLES =====
        // Comunes
        catalogo.add(new Consumible("Agua", "Hidratante, lo básico", 0, Rareza.COMUN, 3.0, 15.0));
        catalogo.add(new Consumible("Pan de jarritas", "Almuerzo misio", 0, Rareza.COMUN, 3.0, 20.0));
        catalogo.add(new Consumible("Vasito de café", "Amargo pero despierta", 0, Rareza.COMUN, 4.0, 18.0));
        catalogo.add(new Consumible("Maracuyá de jarritas", "Dulce y ácido, como el ciclo", 0, Rareza.COMUN, 3.0, 12.0));
        
        // Raros
        catalogo.add(new Consumible("Menú de FC", "Entrada, segundo y bebida", 0, Rareza.RARO, 30.0, 45.0));
        catalogo.add(new Consumible("Siesta en el pasto de FC", "Como 50 horas bien dormidas", 0, Rareza.RARO, 35.0, 60.0));

        // Épicos
        catalogo.add(new Consumible("Volt", "Energizante para continuar sin dormir", 0, Rareza.EPICO, 80.0, 90.0));

        // Legendarios
        catalogo.add(new Consumible("Comida de skipper", "Revitalizador total", 0, Rareza.LEGENDARIO, 250.0, 180.0));

        // ===== ARMADURAS =====
        //Comunes
        catalogo.add(new Armadura("Polo de la fc", "huele a sudor", 0, Rareza.COMUN, 0, 0));

        //Raras
        catalogo.add(new Armadura("Bata de laboratorio", "manchado de reactivos", 0, Rareza.RARO, 0, 0));

        //Épicas

        //Legendarias
        catalogo.add(new Armadura("Toga de graduación", "para que egreses ya", 0, Rareza.LEGENDARIO, 0, 0));
    }

    private static void cargarConsumibles() {
        // ===== CONSUMIBLES =====
        // Comunes
        catalogoConsumibles.add(new Consumible("Agua", "Hidratante, lo básico", 0, Rareza.COMUN, 3.0, 15.0));
        catalogoConsumibles.add(new Consumible("Pan de jarritas", "Almuerzo misio", 0, Rareza.COMUN, 3.0, 20.0));
        catalogoConsumibles.add(new Consumible("Vasito de café", "Amargo pero despierta", 0, Rareza.COMUN, 4.0, 18.0));
        catalogoConsumibles.add(new Consumible("Maracuyá de jarritas", "Dulce y ácido, como el ciclo", 0, Rareza.COMUN, 3.0, 12.0));
        
        // Raros
        catalogoConsumibles.add(new Consumible("Menú de FC", "Entrada, segundo y bebida", 0, Rareza.RARO, 30.0, 45.0));
        catalogoConsumibles.add(new Consumible("Siesta en el pasto de FC", "Como 50 horas bien dormidas", 0, Rareza.RARO, 35.0, 60.0));

        // Épicos
        catalogoConsumibles.add(new Consumible("Volt", "Energizante para continuar sin dormir", 0, Rareza.EPICO, 80.0, 90.0));

        // Legendarios
        catalogoConsumibles.add(new Consumible("Comida de skipper", "Revitalizador total", 0, Rareza.LEGENDARIO, 250.0, 180.0));
    }

    private static void cargarArmas(){
        // Comunes
        catalogoArmas.add(new Arma("Hoja bond", "Corta como un papel... y duele igual", 0, Rareza.COMUN, 2.0 , 3.0 ));
        catalogoArmas.add(new Arma("Lápiz", "Mina 2B, punta de guerra", 0, Rareza.COMUN, 2.0, 5.0));
        catalogoArmas.add(new Arma("Regla", "Metálica y sin piedad", 0, Rareza.COMUN, 5.0, 7.0));
        catalogoArmas.add(new Arma("Plumón de pizarra", "Deja marca, literalmente", 0, Rareza.COMUN, 4.0, 6.0));

        // Raras
        catalogoArmas.add(new Arma("Calculadora", "Potencia exámenes y golpes", 0, Rareza.RARO, 35.0, 22.0));
        catalogoArmas.add(new Arma("Mochila FC", "Pesa más que tus problemas", 0, Rareza.RARO, 40.0, 28.0));

        // Épicas
        catalogoArmas.add(new Arma("Hacha", "El arma definitiva del ciclo eterno", 0, Rareza.EPICO, 120.0, 55.0));
        catalogoArmas.add(new Arma("Planchita", "Intimida a cualquier enemigo", 0, Rareza.EPICO, 100.0, 65.0));

        // Legendarias
        catalogoArmas.add(new Arma("Laptop", "Compila y aplasta", 0, Rareza.LEGENDARIO, 300.0, 110.0));
    }

    private static void cargarArmaduras(){
        //Comunes
        catalogoArmaduras.add(new Armadura("Polo de la fc", "huele a sudor", 0, Rareza.COMUN, 0, 0));

        //Raras
        catalogoArmaduras.add(new Armadura("Bata de laboratorio", "manchado de reactivos", 0, Rareza.RARO, 0, 0));

        //Épicas

        //Legendarias
        catalogoArmaduras.add(new Armadura("Toga de graduación", "para que egreses ya", 0, Rareza.LEGENDARIO, 0, 0));
    }

    /*
    public static Item buscarArmadura(String nombre) {
        for (Item i : getCatalogoArmaduras()) {
            if (i.getNombre().equals(nombre)) {
                return i;
            }
        }
        return null;
    }

    public static Item buscarConsumible(String nombre) {
        for (Item i : getCatalogoConsumibles()) {
            if (i.getNombre().equals(nombre)) {
                return i;
            }
        }
        return null;
    }

    public static Item buscarArma(String nombre) {
        for (Item i : getCatalogoArmas()) {
            if (i.getNombre().equals(nombre)) {
                return i;
            }
        }
        return null;
    }
    */

    public static Item buscarItem(String nombre) {
        for (Item i : getCatalogo()) {
            if (i.getNombre().equals(nombre)) {
                return i;
            }
        }
        return null;
    }
}
