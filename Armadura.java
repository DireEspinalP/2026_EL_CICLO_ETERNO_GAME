public class Armadura extends Item {
    private double bonusDef;
    private boolean equipada;  

    public Armadura(String nombre, String descripcion, int cantidad, Rareza rareza, double valor, double bonusDef) {
        super(nombre, descripcion, cantidad, 1, rareza, valor);
        this.bonusDef = bonusDef;
        this.equipada = false;  
    }

    public double getBonusDef() { return bonusDef; }
    public boolean isEquipada() { return equipada; }                      
    public void setEquipada(boolean equipada) { this.equipada = equipada; }

    @Override 
    public void usar(Player jugador) {
        if (equipada) {                                                   
            System.out.println(nombre + " ya está equipada.");
            return;
        }
        jugador.setDef(jugador.getDef() + bonusDef);
        equipada = true;                                                  
        System.out.println(jugador.getName() + " equipa " + nombre + ": defensa +" + bonusDef);
    }
}