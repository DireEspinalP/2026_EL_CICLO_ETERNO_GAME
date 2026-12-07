import java.util.Scanner;
import java.util.Random;

public class NPC extends PJS {
    
    // Constructor (ACTUALIZADO: ahora recibe escudo)
    public NPC(String name, double hp, double atk, double def, boolean isAlive, double cash, double escudo, Inventario inventario){
        super(name, hp, atk, def, isAlive, cash, escudo, inventario);
    }

    public void interactuar(Player player, Scanner sc){
        Random rand = new Random();
        int opc;        // => opcion para elegir en el menu
        int itemIndex;  // => opcion para elegir el tipod e item a comprar
        int contInv = rand.nextInt(5) ; // => Contador de inventario, para saber si puede vender algo o no

        System.out.println(this.name + ": Hola " + player.getName() + ", mi nombre es " + this.name + ". ¿En qué te puedo ayudar?");
        
        menu:
        
        do {
            // menu
            System.out.println("1. Comprarle algo");
            System.out.println("2. Despedirse");

            opc = sc.nextInt();
            sc.nextLine();

            switch(opc){
                case 1: // comprar
                    
                    if (contInv == 0) System.out.println(this.name + ": Lo siento, no tengo nada para venderte en este momento.");
                    else {
                        System.out.println(this.name + ": Claro! ¿Qué tipo de objeto desearias comprar?"); 
                        System.out.println("1. Consumible.");
                        System.out.println("2. Arma.");
                        System.out.println("3. Armadura.");
                        itemIndex = sc.nextInt();
                        sc.nextLine();

                        switch (itemIndex) {
                            case 1:
                                System.out.println(this.name + ": ¿Quieres comprar un consumible?");
                                venderConsumible(player, sc);
                                break;
                        
                            case 2:
                                System.out.println(this.name + ": ¿Quieres comprar un arma?");
                                venderArma(player, sc);
                                break;
                    
                            case 3:
                                System.out.println(this.name + ": ¿Quieres comprar una armadura?");
                                venderArmadura(player, sc);
                                break;

                            default:
                        }
                    }

                    break;
                
                case 2: // despedirse
                    System.out.println(this.name + ": ¡Hasta luego, " + player.getName() + "!");
                    break menu;
                default:
                    System.out.println(this.name + ": Opción inválida. Por favor, elija otra opción.");
                    break;
            }
        } while (opc != 2);
    }


    // métodos para vender items al jugador
    public void venderConsumible(Player player, Scanner sc){
        Random rand = new Random(); 
        int i = rand.nextInt(100);
        Catalogo.getCatalogoConsumibles();
        
        if(i < 70){
            int index = rand.nextInt(4); 
            Item item = Catalogo.catalogoConsumibles.get(index); 
            comprar(sc,player,item);
        }else if( i>=70 && i<=90){
            int index = rand.nextInt(4) + 4; 
            Item item = Catalogo.catalogoConsumibles.get(index);
            comprar(sc,player,item);
        }else if (i>90 && i<=99){
            int index = 6; 
            Item item = Catalogo.catalogoConsumibles.get(index);
            comprar(sc,player,item);
        }else{
            int index = 7; 
            Item item = Catalogo.catalogoConsumibles.get(index);
            comprar(sc,player,item);
        }
    }

    public void venderArma(Player player, Scanner sc){
        Random rand = new Random(); 
        int i = rand.nextInt(100);
        Catalogo.getCatalogoArmas();
        
        if(i < 70){
            int index = rand.nextInt(4); 
            Item item = Catalogo.catalogoArmas.get(index); 
            comprar(sc,player,item);
        }else if( i>=70 && i<=90){
            int index = rand.nextInt(4) + 4; 
            Item item = Catalogo.catalogoArmas.get(index);
            comprar(sc,player,item);
        }else if (i>90 && i<=99){
            int index = rand.nextInt(2) + 6; 
            Item item = Catalogo.catalogoArmas.get(index);
            comprar(sc,player,item);
        }else{
            int index = 8; 
            Item item = Catalogo.catalogoArmas.get(index);
            comprar(sc,player,item);
        }
    }

    public void venderArmadura(Player player, Scanner sc){ // falta que agreguen mas armaduras
        Random rand = new Random(); 
        int i = rand.nextInt(100);
        Catalogo.getCatalogoArmaduras();
        
        if(i < 70){
            int index = rand.nextInt(4); 
            Item item = Catalogo.catalogoArmaduras.get(index); 
            comprar(sc,player,item);
        }else if( i>=70 && i<=90){
            int index = rand.nextInt(4) + 4; 
            Item item = Catalogo.catalogoArmaduras.get(index);
            comprar(sc,player,item);
        }else if (i>90 && i<=99){
            int index = rand.nextInt(2) + 6; 
            Item item = Catalogo.catalogoArmaduras.get(index);
            comprar(sc,player,item);
        }else{
            int index = 8; 
            Item item = Catalogo.catalogoArmaduras.get(index);
            comprar(sc,player,item);
        }
    }
    

    public void comprar(Scanner sc, Player player, Item item){
        int opc;

        this.inventario.agregarItem(item.getNombre(), 1);

        System.out.println(this.name + ": Tengo un " + item.getNombre() + ". ¿Quieres comprarlo por " + item.getValor() + " soles?");
        System.out.println("1. Aceptar");
        System.out.println("2. Rechazar");
        
        opc = sc.nextInt();

        if(opc == 1){
            if(player.getCash() >= item.getValor()){
                player.setCash(player.getCash() - item.getValor());
                this.cash += item.getValor();

                System.out.println(player.getName() + " ha comprado un " + item.getNombre() + " por " + item.getValor() + " soles.");
                player.inventario.agregarItem(item.getNombre(), 1);
                this.inventario.eliminarItem(item.getNombre());
                player.ganarExp(4.5);

            }else{
                System.out.println(player.getName() + " no tiene suficiente dinero para comprar " + item.getNombre() + ".");
                item = null;

                return;
            }
        }else{
            System.out.println(this.name + ": Está bien, tal vez en otra ocasión.");
        }

    }
}
