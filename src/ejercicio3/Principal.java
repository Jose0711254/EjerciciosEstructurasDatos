package ejercicio3;

import java.util.HashMap;
import java.util.Map;

public class Principal {
    public static void main(String[] args) {
        HashMap<String, Integer> inventario = new HashMap<>();

        gestionarMap(inventario, "anillo", 2);
        gestionarMap(inventario, "pulsera", 1);
        gestionarMap(inventario, "piercing", 3);

        gestionarMap(inventario, "anillo", 1);

        System.out.println("Inventario actual: ");
        System.out.println(inventario);

        inventario.remove("pulsera");
        System.out.println("\n--- Pulsera eliminada ---");
        System.out.println("\n");

        if (!inventario.containsKey("pulsera")) {
            System.out.println("Confirmado, la pulsera no existe en el inventario.");
        }

        gestionarMap(inventario, "reloj", 2);
        gestionarMap(inventario, "collar", 4);

        System.out.println("\n");
        System.out.println("Inventario final: ");
        mostrarInventario(inventario);
    }

    public static void gestionarMap(HashMap<String, Integer> inventario, String item, int cantidad) {
        if (inventario.containsKey(item)) {
            inventario.put(item, inventario.get(item) + cantidad);
        }else{
            inventario.put(item, cantidad);
        }
    }

    public static void mostrarInventario(HashMap<String, Integer> inventario) {
        for (Map.Entry<String, Integer> entrada : inventario.entrySet()) {
            System.out.println("Item: " + entrada.getKey() + " - Cantidad: " + entrada.getValue());
        }
    }
}
