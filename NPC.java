import java.util.Scanner;

public class NPC extends PJS {
    
    // Constructor
    public NPC(String name, double hp, double atk, double def, boolean isAlive, double cash){
        super(name, hp, atk, def, isAlive, cash);
    }

    public void interactuar(Player player, Scanner sc){
        int opc;
        int itemIndex;
        int contInv = 1;
        System.out.println(this.name + ": Hola " + player.getName() + ", mi nombre es " + this.name + ". ¿En qué te puedo ayudar?");
        
        menu:
        
        do {
            System.out.println("1. Comprarle algo");
            System.out.println("2. Intercambiar con el/ella");
            System.out.println("3. Despedirse");

            opc = sc.nextInt();
            sc.nextLine();

            switch(opc){
                case 1:
                    //Esperar la clase inventario para hacer el conteo de objetos del NPC
                    if (contInv == 0){
                        System.out.println(this.name + ": Lo siento, no tengo nada para venderte en este momento.");
                    } else {
                        System.out.println("Elije la categoria que deseas adquirir (4 para regresar): "); 
                        System.out.println("1: Consumible.");
                        System.out.println("2: Arma.");
                        System.out.println("3: Armadura.");
                        itemIndex = sc.nextInt();
                        sc.nextLine();

                        switch (itemIndex) {
                            case 1:
                                venderConsumible(player, sc);
                                break;
                        
                            case 2:
                                //comprar arma
                                break;
                    
                            case 3:
                                //comprar armadura
                                break;

                            case 4:
                                break ;
                    
                            default:
                                System.out.println("Ingrese una opcion valida.");
                                break;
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
            }
        } while (opc != 3);
    }


    public Consumible venderConsumible(Player player, Scanner sc){
        Consumible item = null;
        int opc;

        System.out.println(this.name + ": Tengo un paneton. ¿Quieres comprarlo por 20 soles?");
        System.out.println("1. Aceptar");
        System.out.println("2. Rechazar");
        
        opc = sc.nextInt();

        if(opc == 1){
            item = new Consumible("Agua", "Hidratante, lo básico", 0, Rareza.COMUN, 3.0, 15.0);
            if(player.getCash() >= 20){
                player.setCash(player.getCash() - 20);
                this.cash += 20;

                System.out.println(player.getName() + " ha comprado un " + item.getNombre() + " por 20 soles.");
                
                return item;
            }else{
                System.out.println(player.getName() + " no tiene suficiente dinero para comprar " + item.getNombre() + ".");
                item = null;

                return item;
            }
        }else{
            System.out.println(this.name + ": Está bien, tal vez en otra ocasión.");
        }

        return null;    
    }

    /*public Arma comprarArma(Player player, Scanner sc){
        
        String nomWeapon;
        


    }*/

    /* 
    public Arma venderArma(Player player){
        Arma item = null;
    }
    */

    /* 
    public Armadura venderArmadura(Player player){
        Armadura item = null; // necesitamos item armadura 
    }
    */ 
    


}
