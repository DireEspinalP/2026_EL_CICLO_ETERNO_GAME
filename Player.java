public class Player extends PJS {
    // Atributos
    private double exp;
    private int lvl;
    private double maxhp;
    

    // Constructor (AQUÍ ESTÁ EL CAMBIO CLAVE: incluimos 'escudo' al final)
    public Player(String name, double hp, double maxhp, double atk, double def, double exp, int lvl, boolean isAlive, double cash, double escudo, Inventario inventario) {  
        super(name, hp, atk, def, isAlive, cash, escudo, inventario); 
        this.exp = exp;
        this.maxhp = maxhp;
        this.lvl = lvl;
    }

    // Getters
    public double getMaxHp()            {return maxhp;}
    public double getExp()              {return exp;}
    public int    getLvl()              {return lvl;}
    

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

        this.hp -= danoFinal - (danoFinal * (this.def / 100.0));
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
            this.ganarExp(objetivo.getExp());
            this.setCash(this.getCash() + objetivo.getCash());
            return;
        }
        atackEnemy(objetivo);
    }

    @Override
    public void atack(Boss objetivo){
        if (!objetivo.isAlive) {
            System.out.println("Jefe derrotado.");
            this.ganarExp(objetivo.getBossExp());
            this.setCash(this.getCash() + objetivo.getCash());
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

    public void subirNivel(){
        this.lvl++;
        this.maxhp += 10.0;
        this.hp = this.maxhp; 
        this.atk += 2.0;

        if(this.lvl == 10){
            System.out.println("¡Felicidades! " + this.name + " haz alcanzado el nivel maximo, el nivel " + this.lvl + "!");
            return;
        }

        System.out.println("¡Felicidades! " + this.name + " ha subido al nivel " + this.lvl + "!");
    }

    public void ganarExp(double exp){
        this.exp += exp;
        System.out.println(this.name + " has ganado " + exp + " de exp.");

        if(this.exp >= 100.0 && this.lvl == 1){
            this.setExp(this.exp - 100.0);
            this.subirNivel();
        }else if(this.exp >= 200.0 && this.lvl == 2){
            this.setExp(this.exp - 200.0);
            this.subirNivel();
        }else if(this.exp >= 300.0 && this.lvl == 3){
            this.setExp(this.exp - 300.0);
            this.subirNivel();
        }else if(this.exp >= 400.0 && this.lvl == 4){
            this.setExp(this.exp - 400.0);
            this.subirNivel();
        }else if(this.exp >= 500.0 && this.lvl == 5){
            this.setExp(this.exp - 500.0);
            this.subirNivel();
        }else if(this.exp >= 600.0 && this.lvl == 6){
            this.setExp(this.exp - 600.0);
            this.subirNivel();
        }else if(this.exp >= 700.0 && this.lvl == 7){
            this.setExp(this.exp - 700.0);
            this.subirNivel();
        }else if(this.exp >= 800.0 && this.lvl == 8){
            this.setExp(this.exp - 800.0);
            this.subirNivel();
        }else if(this.exp >= 900.0 && this.lvl == 9){
            this.setExp(this.exp - 900.0);
            this.subirNivel();
        }else if(this.exp >= 1000.0 && this.lvl == 10){
            this.setExp(1000.0);
        }
    }

    @Override 
    public void stats(){
        System.out.println("--- Estadísticas ---");
        System.out.printf("Nombre: %15s\n", this.name);
        System.out.printf("Vida: %17.1f/%1.1f\n", this.hp, this.maxhp);
        System.out.printf("Ataque: %15.1f\n", this.atk);
        System.out.printf("Defensa: %14.1f\n", this.def);
        System.out.printf("Nivel: %16d\n", this.lvl);
        System.out.printf("Experiencia: %10.1f\n", this.exp);
        System.out.printf("Dinero: %14.1f\n", this.cash);
    }
}
