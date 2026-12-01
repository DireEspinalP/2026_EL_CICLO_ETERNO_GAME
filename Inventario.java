import java.util.Map;
import java.util.List;
import java.util.HashMap;

public class Inventario {

    private Map<String, Item> items;

    public Inventario(List<Item> catalogoArmas, List<Item> catalogoConsumibles, List<Item> catalogoArmaduras) {
        items = new HashMap<>();
        for (Item item : catalogoArmas) {
            item.setCantidad(0);
            items.put(item.getNombre(), item);
        }

        for (Item item : catalogoConsumibles) {
            item.setCantidad(0);
            items.put(item.getNombre(), item);
        }

        for (Item item : catalogoArmaduras) {
            item.setCantidad(0);
            items.put(item.getNombre(), item);
        }
    }

    public void agregarItem(String nombre, int cantidad) {
        Item item = items.get(nombre);
        if (item == null) {
            System.out.println("Error: '" + nombre + "' no existe.");
            return;
        }
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad debe ser positiva.");
            return;
        }
        int espacioDisponible = item.getMaxStack() - item.getCantidad();
        if (espacioDisponible <= 0) {
            System.out.println("Stack lleno para el ítem " + nombre + ".");
            return;
        }
        int agregar = Math.min(espacioDisponible, cantidad);
        item.sumarCantidad(agregar);
        if (agregar < cantidad) {
            System.out.println("Solo se agregaron " + agregar + " de " + cantidad + " (stack lleno).");
        }
    }

    public int getCantidad(String nombre) {
        Item item = items.get(nombre);
        return (item == null) ? 0 : item.getCantidad();
    }

    public boolean tieneItem(String nombre) {
        return getCantidad(nombre) > 0;
    }

    public boolean usarItem(String nombre, Player jugador) {
        Item item = items.get(nombre);
        if (item == null || item.getCantidad() <= 0) {
            System.out.println("No tienes " + nombre + ".");
            return false;
        }


        if (item instanceof Arma) {
            Arma nueva = (Arma) item;

            if (nueva.isEquipada()) {
                System.out.println(nueva.getNombre() + " ya está equipada.");
                return false;
            }

            for (Item i : items.values()) {
                if (i instanceof Arma) {
                    Arma otra = (Arma) i;
                    if (otra.isEquipada()) {
                        jugador.setAtk(jugador.getAtk() - otra.getBonusAtk());
                        otra.setEquipada(false);
                        System.out.println("Desequipaste " + otra.getNombre());
                    }
                }
            }

            nueva.usar(jugador);
            return true;
        }

        if (item instanceof Armadura) {
            Armadura nueva = (Armadura) item;

            if (nueva.isEquipada()) {
                System.out.println(nueva.getNombre() + " ya está equipada.");
                return false;
            }

            for (Item i : items.values()) {
                if (i instanceof Armadura) {
                    Armadura otra = (Armadura) i;
                    if (otra.isEquipada()) {
                        jugador.setDef(jugador.getDef() - otra.getBonusDef());
                        otra.setEquipada(false);
                        System.out.println("Desequipaste " + otra.getNombre());
                    }
                }
            }

            nueva.usar(jugador);
            return true;
        }

        item.usar(jugador);
        item.setCantidad(item.getCantidad() - 1);
        if (item.getCantidad() == 0) {
            System.out.println(nombre + " se agotó.");
        }
        return true;
    }


    public void mostrar() {
        System.out.println("=== INVENTARIO ===");
        boolean vacio = true;
        for (Item item : items.values()) {
            if (item.getCantidad() > 0) {
                String marca = "";
                if (item instanceof Arma && ((Arma) item).isEquipada()) {
                    marca = " [equipada]";
                } else if (item instanceof Armadura && ((Armadura) item).isEquipada()) {
                    marca = " [equipada]";
                }
                System.out.println("- " + item.getNombre() + " x" + item.getCantidad() + marca);
                vacio = false;
            }
        }
        if (vacio) {
            System.out.println("(vacío)");
        }
    }

    public boolean estaVacio() {
        for (Item item : items.values()) {
            if (item.getCantidad() > 0) return false;
        }
        return true;
    }

    public void eliminarItem(String nombre) {
        Item item = items.get(nombre);
        if (item != null) {
            item.setCantidad(0);
            System.out.println(nombre + " eliminado del inventario.");
        }
    }
}