import java.util.Random ;

public class CofreComun extends Cofre {

    public CofreComun() {
        super("Cofre Común") ;
    }

    @Override
    protected Rareza elegirRareza() {
        int p = new Random().nextInt(100) ;
        if (p < 70) return Rareza.COMUN ;
        if (p < 90) return Rareza.RARO ;
        if (p < 99) return Rareza.EPICO ;
        return Rareza.LEGENDARIO ;
    }

    @Override
    protected int cantidadDeItems() {
        return 1 ;
    }
}