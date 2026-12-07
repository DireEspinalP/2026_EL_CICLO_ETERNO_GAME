import java.util.Scanner;

public class Prueba {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        NPC npc = new NPC("Preston", 100.0, 0, 0, true, 120.0, 0, new Inventario(Catalogo.getCatalogo()));
        Player player = new Player("tu", 100.0, 100.0, 10.0, 10.0, 0.0, 1, true, 120.0, 10.0, new Inventario(Catalogo.getCatalogo()));

        NPC npc1 = new NPC("Preston", 100.0, 0, 0, true, 120.0, 0, new Inventario(Catalogo.getCatalogo()));

        npc.interactuar(player,sc);
        npc1.interactuar(player,sc);
    }
}
