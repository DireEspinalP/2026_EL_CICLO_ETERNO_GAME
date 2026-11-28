import java.util.Random ;

public class CofreEpico extends Cofre {

    public CofreEpico() {
        super("Cofre Épico") ;
    }

    @Override
    protected Rareza elegirRareza() {
        int p = new Random().nextInt(100) ;
        if (p < 15) return Rareza.COMUN ;
        if (p < 50) return Rareza.RARO ;
        if (p < 90) return Rareza.EPICO ;
        return Rareza.LEGENDARIO ;
    }

    @Override
    protected int cantidadDeItems() {
        return 1 + new Random().nextInt(2) ;
    }
}