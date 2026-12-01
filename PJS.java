public abstract class PJS implements Combate {
    // Atributos (unión de ambas ramas)
    protected String name;
    protected double hp;
    protected double atk;
    protected double def;
    protected boolean isAlive;
    protected double cash;
    protected Inventario inventario = new Inventario(Catalogo.getCatalogoArmaduras(), Catalogo.getCatalogoConsumibles(), Catalogo.getCatalogoArmas());
    
    // Constructor
    public PJS(String name,double hp, double atk, double def,  boolean isAlive, double cash){
    protected double escudo;           // <-- De la rama Incoming
    protected double kEscudo = 50.0;   // <-- De la rama Incoming

    // Constructor (con el parámetro escudo)
    public PJS(String name, double hp, double atk, double def, boolean isAlive, double cash, double escudo){
        this.name = name;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.isAlive = isAlive;
        this.cash = cash;
        this.escudo = escudo;
    }

    // Getters
    public String getName()             {return name;}
    public double getHp()               {return hp;}
    public double getAtk()              {return atk;}
    public double getDef()              {return def;}
    public boolean getIsAlive()         {return isAlive;}
    public double getCash()             {return cash;}
    public Inventario getInventario()   {return inventario;}
    public double getEscudo()  {return escudo;}

    // Setters
    public void setName(String name)       {this.name = name;}
    public void setHp(double hp)           {this.hp = hp;}
    public void setAtk(double atk)         {this.atk = atk;}        
    public void setDef(double def)         {this.def = def;}
    public void setIsAlive(boolean isAlive){this.isAlive = isAlive;}
    public void setCash(double cash)       {this.cash = cash;}
    public void setEscudo(double escudo)   {this.escudo = escudo;}
}

// La interfaz Combate se queda igual que en tu HEAD
interface Combate {
    public void damage(double cant);
    default void atack(Boss objetivo){}
    default void atack(Enemy objetivo){}
    default void atack(Player objetivo){}
    default void atackEnemy(Enemy objetivo){}
    default void atackPlayer(Player objetivo){}
    default void atackBoss(Boss objetivo){}
    default void stats(){}
}
