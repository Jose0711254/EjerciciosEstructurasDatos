package ejercicio3;

import java.util.HashMap;

public class Principal {
    public static void main(String[] args) {
        HashMap<String, Integer> inventario = new HashMap<>();

        gestionarMap(inventario, "anillo", 2);
        gestionarMap(inventario, "pulsera", 1);
        gestionarMap(inventario, "piercing", 3);

        gestionarMap(inventario, "anillo", 1);

        System.out.println(inventario);
    }

    public static void gestionarMap(HashMap<String, Integer> inventario, String item, int cantidad) {
        if (inventario.containsKey(item)) {
            inventario.put(item, inventario.get(item) + cantidad);
        }else{
            inventario.put(item, cantidad);
        }
    }
}
