package ejercicio2;

import java.util.ArrayList;
import java.util.Collections;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(23);
        numeros.add(55);
        numeros.add(2);
        numeros.add(14);
        numeros.add(78);

        System.out.println(numeros);

        for (Integer numero : numeros) {
            System.out.println(numero);
        }

        int sumaNumeros = 0;
        for (Integer suma : numeros) {
            sumaNumeros += suma;
        }
        System.out.println("La suma total de los números es: " + sumaNumeros);

        int mayor = Collections.max(numeros);
        System.out.println("El número mayor es: " + mayor);
    }
}
