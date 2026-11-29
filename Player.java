public class Player extends PJS implements Combate {
    // Atributos
    private double exp;
    private int lvl;
    private double maxhp;
    private Inventario inventario = new Inventario(Catalogo.getCatalogo());

    // Constructor (AQUÍ ESTÁ EL CAMBIO CLAVE: incluimos 'escudo' al final)
    public Player(String name, double hp, double maxhp, double atk, double def, double exp, int lvl, boolean isAlive, double cash, double escudo) {  
        super(name, hp, atk, def, isAlive, cash, escudo); 
        this.exp = exp;
        this.maxhp = maxhp;
        this.lvl = lvl;
    }

    // Getters
    public double getMaxHp(){return maxhp;}
    public double getExp()  {return exp;}
    public int    getLvl()  {return lvl;}

    // Setters
    public void setMaxHp(double maxhp) {this.maxhp = maxhp;}
    public void setExp(double exp)     {this.exp = exp;}
    public void setLvl(int lvl)        {this.lvl = lvl;}
    public void setDef(double def)     {this.def = def;}

    // --- Métodos ---
    @Override
    public void damage(double cant) {
        double danoFinal = cant;

        // Lógica del escudo (de la rama Incoming)
        if (this.escudo > 0) {
            double factorRestante = this.kEscudo / (this.escudo + this.kEscudo);
            danoFinal = cant * factorRestante;
            double absorbido = cant - danoFinal;

            this.escudo -= absorbido;
            if (this.escudo < 0) {
                this.escudo = 0;
            }
            System.out.println("El escudo absorbió " + String.format("%.2f", absorbido) + " de daño. Escudo restante: " + String.format("%.2f", this.escudo));
        }

        this.hp -= danoFinal;
        if (this.hp <= 0) {
            this.hp = 0;
            this.isAlive = false;
        }

        System.out.println("Recibiste " + String.format("%.2f", danoFinal) + " de daño en vida.");
        System.out.println("Vida restante: " + String.format("%.2f", this.hp));
        if (!this.isAlive) {
            System.out.println("El jugador " + this.name + " ha perecido");
        }
    }

    // Ataques (de la rama HEAD)
    @Override     
    public void atack(Enemy objetivo) {
        if (!objetivo.isAlive) {
            System.out.println("Entidad derrotada.");
            return;
        }
        atackEnemy(objetivo);
    }

    @Override
    public void atack(Boss objetivo){
        if (!objetivo.isAlive) {
            System.out.println("Jefe derrotado.");
            return;
        }
        atackBoss(objetivo);
    }
    
    @Override 
    public void atackEnemy(Enemy objetivo){
        System.out.println(this.name + " lanza un ataque a " + objetivo.getName());
        objetivo.damage(this.atk);  
    }

    @Override  
    public void atackBoss(Boss objetivo){
        System.out.println(this.name + " lanza un ataque a " + objetivo.getName());
        objetivo.damage(this.atk);  
    }

    @Override 
    public void stats(){
        System.out.println("--- Estadísticas ---");
        System.out.printf("Nombre: %15s\n", this.name);
        System.out.printf("Vida: %17.1f/%1.1f\n", this.hp, this.maxhp);
        System.out.printf("Ataque: %15.1f\n", this.atk);
        System.out.printf("Defensa: %14.1f\n", this.def);
        System.out.printf("Nivel: %16d\n", this.lvl);
    }
}
