import java.util.Scanner;
import java.util.Random;
import java.util.List;

public class NPC extends PJS {
    
    // Constructor (ACTUALIZADO: ahora recibe escudo)
    public NPC(String name, double hp, double atk, double def, boolean isAlive, double cash, double escudo){
        super(name, hp, atk, def, isAlive, cash, escudo);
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

                case 2: // tradear
                    if (contInv == 0) System.out.println(this.name + ": Lo siento, no tengo nada para intercambiarte en este momento.");
                    else{
                        System.out.println("Perfecto! ¿Qué tipo de objeto desearias intercambiar?");
                        System.out.println("1. Consumible.");
                        System.out.println("2. Arma.");
                        System.out.println("3. Armadura.");
                        itemIndex = sc.nextInt();
                        sc.nextLine();

                        switch (itemIndex) {
                            case 1:
                                
                                
                                break;
                        
                            case 2:
                                
                                
                                break;
                    
                            case 3:
                                
                                
                                break;

                            default:
                        }

                    }    


                    break;
                
                case 3:
                    System.out.println(this.name + ": ¡Hasta luego, " + player.getName() + "!");
                    break menu;
                
                default:
                    System.out.println("Ingrese una opcion valida");
                    break;
                }
                                System.out.println("Ingrese una opcion valida.");
                                break;
                        }
                    }
                    break;

                case 2:
                    // =>  Se usara el inventario del jugador
                    break;
                    
                case 3:
                    System.out.println(this.name + ": ¡Hasta luego, " + player.getName() + "!");
                    break menu;
                
                default:
                    System.out.println("Ingrese una opcion valida");
            }
        } while (opc != 3);
    }


    // métodos para vender items al jugador
    public void venderConsumible(Player player, Scanner sc){
        List<Item> catalogoConsumibles = Catalogo.getCatalogoConsumibles();
        Random rand = new Random(catalogoConsumibles.size());
        int i = rand.nextInt();

        Item item = catalogoConsumibles.get(i);
        this.inventario.agregarItem(item.getNombre(), 1);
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
                this.inventario.eliminarItem(item.getNombre());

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
        this.inventario.agregarItem(item.getNombre(), 1);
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
                this.inventario.eliminarItem(item.getNombre());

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
        this.inventario.agregarItem(item.getNombre(), 1);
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
                this.inventario.eliminarItem(item.getNombre());
            }else{
                System.out.println(player.getName() + " no tiene suficiente dinero para comprar " + item.getNombre() + ".");
                item = null;

                return;
            }
        }else{
            System.out.println(this.name + ": Está bien, tal vez en otra ocasión.");
        }
    }
    

    // métodos para intercambiar items con el jugador
    public void intercambiarConsumible(Player player, Scanner sc){
        List<Item> catalogoConsumibles = Catalogo.getCatalogoConsumibles();
        Random rand = new Random(catalogoConsumibles.size());
        int i = rand.nextInt();

        Item item = catalogoConsumibles.get(i);
        this.inventario.agregarItem(item.getNombre(), 1);

        // ...
    }

    public void intercambiarArma(Player player, Scanner sc){
        List<Item> catalogoArmas = Catalogo.getCatalogoArmas();
        Random rand = new Random(catalogoArmas.size());
        int i = rand.nextInt();

        Item item = catalogoArmas.get(i);
        this.inventario.agregarItem(item.getNombre(), 1);

        // ...
    }

    public void intercambiarArmadura(Player player, Scanner sc){
        List<Item> catalogoArmaduras = Catalogo.getCatalogoArmaduras();
        Random rand = new Random(catalogoArmaduras.size());
        int i = rand.nextInt();

        Item item = catalogoArmaduras.get(i);
        this.inventario.agregarItem(item.getNombre(), 1);

        // ...
    }

    public void trade(Player player, Item item, Scanner sc){

        /*
        Sistema:
        inventario NPC  /   inventario Player 
        se ofrece un item COMUN <> item COMUN del 
        se ofrece un item RARO <> 2 items COMUNES o 1 item RARO 
        se ofrece un item EPICO <> 3 items COMUNES o 2 items RAROS o 1 item EPICO
        se ofrece un item LEGENDARIO <> 4 items COMUNES o 3 items RAROS o 2 items EPICOS o 1 item LEGENDARIO
        */

        int opc;
        if(item.getRareza() == Rareza.COMUN){
            System.out.println(this.name + ": Tengo un " + item.getNombre() + ". ¿Quieres intercambiarlo por algo de tu inventario?");
            System.out.println("1. Aceptar");
            System.out.println("2. Rechazar");
            opc = sc.nextInt();

            if(opc == 1){
                System.out.println(this.name + ": Perfecto! ¿Qué objeto deseas intercambiar?");
                player.getInventario().mostrar();

                System.out.println("Ingrese el nombre del objeto que desea intercambiar:");
                String nombreItem = sc.nextLine();

                System.out.println(this.name + ": Has seleccionado " + nombreItem);

                System.out.println("Ingrese la cantidad del objeto que desea intercambiar:");
                // int cantidadItem = sc.nextInt();

                
                // ...
            }
        }
    }
    


}
