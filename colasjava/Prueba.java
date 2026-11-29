/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colasjava;

/**
 *
 * @author aidas
 */
public class Prueba {

    /**
     * Punto de entrada para ejecutar las pruebas de la cola.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        Cola<String> filaBoletos = new Cola<>();

        System.out.println("¿Cola vacia al iniciar?: " + filaBoletos.isEmpty());
        System.out.println("Tamano inicial: " + filaBoletos.getTamano());

        // Encolar elementos (enqueue) - llegan por el final
        filaBoletos.enqueue("LETRA 1 (A)");
        filaBoletos.enqueue("LETRA 2 (B)");
        filaBoletos.enqueue("LETRA 3 (C)");

        System.out.println("\nDespues de hacer enqueue de 3 elementos:");
        System.out.println("Tamano actual: " + filaBoletos.getTamano());
        System.out.println("Elemento en el frente (peek): " + filaBoletos.peek());

        // Desencolar elementos (dequeue) - salen por el frente en orden FIFO
        System.out.println("\nAtendiendo y desencolando elementos (orden FIFO):");
        while (!filaBoletos.isEmpty()) {
            System.out.println("Dequeue -> " + filaBoletos.dequeue()
                    + " | Restantes: " + filaBoletos.getTamano());
        }

        System.out.println("\n¿Cola vacia al finalizar?: " + filaBoletos.isEmpty());

        // Prueba de excepcion al hacer dequeue en cola vacia
        try {
            filaBoletos.dequeue();
        } catch (IllegalStateException ex) {
            System.out.println("Excepcion controlada correctamente: " + ex.getMessage());
        }
    }
}
