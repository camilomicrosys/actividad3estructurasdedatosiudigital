package actividad3;

public class PilaArray {
    private int[] pila;
    private int tope;

    // Constructor
    public PilaArray(int tamano) {
        pila = new int[tamano];
        tope = -1;
    }

    // Metodo para apilar
    public void push(int dato) {
        if (tope < pila.length - 1) {
            tope++;
            pila[tope] = dato;
        } else {
            System.out.println("La pila esta llena, no se puede agregar mas datos");
        }
    }

    // Metodo para desapilar
    public void pop() {
        if (tope >= 0) {
            System.out.println("Dato eliminado: " + pila[tope]);
            tope--;
        } else {
            System.out.println("La pila esta vacia, no se puede eliminar");
        }
    }

    // Tamano actual
    public int tamanoActual() {
        return tope + 1;
    }

    // Espacio disponible
    public int espacioDisponible() {
        return pila.length - (tope + 1);
    }

    // Verificar si esta llena
    public boolean estaLlena() {
        return tope == pila.length - 1;
    }
}
