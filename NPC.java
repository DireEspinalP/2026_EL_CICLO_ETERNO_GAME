import java.util.Scanner;
import java.util.Random;
import java.util.List;

public class NPC extends PJS {
    
    // Constructor
    public NPC(String name, double hp, double atk, double def, boolean isAlive, double cash){
        super(name, hp, atk, def, isAlive, cash);
    }

    public void interactuar(Player player, Scanner sc){
        Random rand = new Random();
        int opc;        // => opcion para elegir en el menu
        int itemIndex;  // => opcion para elegir el tipod e item a comprar
        int contInv = rand.nextInt(1) ; // => Contador de inventario, para saber si puede vender algo o no

        System.out.println(this.name + ": Hola " + player.getName() + ", mi nombre es " + this.name + ". ¿En qué te puedo ayudar?");
        
        menu:
        
        do {
            // menu
            System.out.println("1. Comprarle algo");
            System.out.println("2. Intercambiar con " + this.name);
            System.out.println("3. Despedirse");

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

                case 2:
                    // =>  Se usara el inventario del jugador
                    break;
                
                case 3:
                    System.out.println(this.name + ": ¡Hasta luego, " + player.getName() + "!");
                    break menu;
                
                default:
                    System.out.println("Ingrese una opcion valida");
                    break;
                }
        } while (opc != 3);
    }


    public void venderConsumible(Player player, Scanner sc){
        List<Item> catalogoConsumibles = Catalogo.getCatalogoConsumibles();
        Random rand = new Random(catalogoConsumibles.size());
        int i = rand.nextInt();

        Item item = catalogoConsumibles.get(i);
        int opc;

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

            }else{
                System.out.println(player.getName() + " no tiene suficiente dinero para comprar " + item.getNombre() + ".");
                item = null;

                return;
            }
        }else{
            System.out.println(this.name + ": Está bien, tal vez en otra ocasión.");
        }
    
    }

    public void venderArma(Player player, Scanner sc){
        List<Item> catalogoArmas = Catalogo.getCatalogoArmas();
        Random rand = new Random(catalogoArmas.size());
        int i = rand.nextInt();

        Item item = catalogoArmas.get(i);
        int opc;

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

            }else{
                System.out.println(player.getName() + " no tiene suficiente dinero para comprar " + item.getNombre() + ".");
                item = null;

                return;
            }
        }else{
            System.out.println(this.name + ": Está bien, tal vez en otra ocasión.");
        }
    }

    public void venderArmadura(Player player, Scanner sc){
        List<Item> catalogoArmaduras = Catalogo.getCatalogoArmaduras();
        Random rand = new Random(catalogoArmaduras.size());
        int i = rand.nextInt();

        Item item = catalogoArmaduras.get(i);
        int opc;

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
