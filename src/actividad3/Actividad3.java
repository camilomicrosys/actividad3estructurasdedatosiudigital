package actividad3;

import java.util.Random;
import java.util.Stack;

public class Actividad3 {
    public static void main(String[] args) {
        Random rand = new Random();

        // Crear pila con tamano 9
        PilaArray pila = new PilaArray(9);

        // Apilar 5 valores aleatorios
        System.out.println("Apilando 5 valores:");
        for (int i = 0; i < 5; i++) {
            int valor = rand.nextInt(100);
            pila.push(valor);
            System.out.println("Valor agregado: " + valor);
        }

        // Mostrar tamano actual
        System.out.println("Tamano actual de la pila: " + pila.tamanoActual());

        // Eliminar un dato
        pila.pop();

        // Mostrar tamano despues de borrar
        System.out.println("Tamano actual despues de borrar: " + pila.tamanoActual());

        // Mostrar espacio disponible
        System.out.println("Espacios disponibles en la pila: " + pila.espacioDisponible());

        System.out.println("Parte 2: Uso de la clase Stack de Java");

        // Crear pilas con Stack
        Stack<Integer> pila1 = new Stack<>();
        Stack<Integer> pila2 = new Stack<>();

        // Agregar 7 datos a la primera pila
        System.out.println("Pila 1:");
        for (int i = 0; i < 7; i++) {
            int valor = rand.nextInt(100);
            pila1.push(valor);
            System.out.println(valor);
        }

        // Pasar datos en orden inverso
        while (!pila1.isEmpty()) {
            pila2.push(pila1.pop());
        }

        // Mostrar pila inversa
        System.out.println("Pila 2 (inversa):");
        for (int valor : pila2) {
            System.out.println(valor);
        }
    }
}
