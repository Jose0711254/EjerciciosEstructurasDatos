package ejercicio1;

import java.util.HashSet;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        HashSet<String> palabras = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce 3 palabras: ");

        for (int i = 0; i < 3; i++) {
            System.out.println("Palabra " + (i + 1) + ": ");
            String lectura = sc.nextLine();
            palabras.add(lectura);
        }

        System.out.println("----------------");
        System.out.println("\n Contenido del Set (sin duplicados):");
        for (String palabra : palabras) {
            System.out.println(palabra);
        }
    }
}
