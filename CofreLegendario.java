import java.util.Random ;

public class CofreLegendario extends Cofre {

    public CofreLegendario() {
        super("Cofre Legendario") ;
    }

    @Override
    protected Rareza elegirRareza() {
        int p = new Random().nextInt(100) ;
        if (p < 5)  return Rareza.COMUN ;
        if (p < 20) return Rareza.RARO ;
        if (p < 60) return Rareza.EPICO ;
        return Rareza.LEGENDARIO ;
    }

    @Override
    protected int cantidadDeItems() {
        return 2 + new Random().nextInt(2) ;
    }
}