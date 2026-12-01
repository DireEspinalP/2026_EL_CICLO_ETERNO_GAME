import java.util.List ;
import java.util.Random ;
import java.util.ArrayList ;

public abstract class Cofre {
    protected String nombre ;
    protected boolean abierto ;

    public Cofre(String nombre) {
        this.nombre = nombre ;
        this.abierto = false ;
    }

    protected abstract Rareza elegirRareza() ;

    protected abstract int cantidadDeItems() ;

    public void abrir(Player jugador) {
        if (abierto) {
            System.out.println("El " + nombre + " ya fue abierto.") ;
            return ;
        }
        abierto = true ;

        int n = cantidadDeItems() ;
        System.out.println("¡Abriste el " + nombre + "! (" + n + " ítem(s))") ;

        for (int i = 0 ; i < n ; i++) {
            Rareza r = elegirRareza() ;
            Item premio = itemAleatorioDeRareza(r) ;

            if (premio == null) {
                System.out.println("  - (vacío en rareza " + r + ")") ;
                continue ;
            }

            int cantidad ;
            if(premio instanceof Consumible){
                cantidad = 1 + new Random().nextInt(3);
            } else{
                cantidad = 1;
            }

            System.out.println("  - [" + premio.getRareza() + "] " + premio.getNombre() + " x" + cantidad) ;

            jugador.getInventario().agregarItem(premio.getNombre(), cantidad) ;
        }
    }

    protected Item itemAleatorioDeRareza(Rareza r) {
        List<Item> filtrados = new ArrayList<>() ;
        for (Item item : Catalogo.getCatalogoArmaduras()) {
            if (item.getRareza() == r) filtrados.add(item) ;
        }

        for (Item item : Catalogo.getCatalogoConsumibles()) {
            if (item.getRareza() == r) filtrados.add(item) ;
        }

        for (Item item : Catalogo.getCatalogoArmas()) {
            if (item.getRareza() == r) filtrados.add(item) ;
        }

        if (filtrados.isEmpty()) return null ;
        return filtrados.get(new Random().nextInt(filtrados.size())) ;
    }

    public boolean estaAbierto() { return abierto ; }
    public String getNombre() { return nombre ; }
}