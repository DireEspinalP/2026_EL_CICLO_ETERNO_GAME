public class CofreComun extends Cofre {
    private final Random ran = new Random();

    public CofreComun() { super("Cofre Común"); }

    @Override
    protected Rareza elegirRareza() {
        int proba = ran.nextInt(100);
        if (proba < 60) return Rareza.COMUN;
        else if (proba < 85) return Rareza.RARO;
        else if (proba < 95) return Rareza.EPICO;
        else return Rareza.LEGENDARIO;
    }

    @Override
    protected int cantidadDeItems() { return 1; }
}