//import java.util.List;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name;
        System.out.println("Escribe el nombre de tu personaje");
        name = sc.nextLine();
        Inventario inventario = new Inventario(Catalogo.catalogo);
        Inventario inventario2 = new Inventario(Catalogo.catalogo);
        Inventario inventario3 = new Inventario(Catalogo.catalogo);

        // Player: 10 parámetros (el último es escudo = 50.0)
        Player player = new Player(name, 200.0, 200.0, 10.0, 0.0, 0.0, 1, true, 0.0, 50.0, inventario);
        
        // Enemy: AHORA necesita el escudo al final (0.0 porque los enemigos no tienen escudo)
        Enemy enemigo = new Enemy("Royer", 250.0, 15.0, 20.5, 15.0, 1, true, 30.0, 0.0, inventario2);

        player.atack(enemigo);
        enemigo.atack(player);

        player.stats();

        System.out.println(String.format("%.2f", player.hp));
        System.out.println(String.format("%.2f", enemigo.hp));

        // Boss: asumo que el último 100.0 ya es el escudo, pero verifícalo con Boss.java
        Boss boss = new Boss("Dire", 500.0, 500.0, 20.0, 50.0, 20.0, true, 500.0, 100.0, 0.0, inventario3);
        boss.explosion(player, 6.0);

        player.atack(boss);
        player.atack(boss);
        player.atack(boss);

        boss.heal();

        System.out.println(boss.getHp());
        

        Cofre cofre = new CofreComun();
        Item item = cofre.itemAleatorioDeRareza(Rareza.COMUN);

        // NPC: AHORA necesita el escudo al final (0.0 porque el NPC no pelea)
        NPC npc = new NPC("Rodrigo", 100.0, 0.0, 0.0, true, 100.0, 0.0, inventario3);
        npc.interactuar(player, sc);
        
        player.getInventario().agregarItem(item.getNombre(), 1);
        System.out.println("Has obtenido: " + item.getNombre() + " x" + 1);
        player.getInventario().mostrar();
        

        Map<Rareza, Integer> rarezaCount = new HashMap<>();
        for (int i = 0; i < 1000; i++) {
            Rareza rareza = cofre.elegirRareza();
            rarezaCount.put(rareza, rarezaCount.getOrDefault(rareza, 0) + 1);
        }
        System.out.println(rarezaCount);

        /*List<Item> itemsFiltrados = cofre.itemAleatorioDeRareza(Rareza.LEGENDARIO);
        for (Item itemsRaros : itemsFiltrados) {
            System.out.println(itemsRaros);
        }
        */ 
    }
}