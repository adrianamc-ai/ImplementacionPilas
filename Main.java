/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pilas;

/**
 *
 * @author adria
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         //crear una pila
        Pila pila = new Pila();

        System.out.println("=== PRUEBAS DE LA PILA ===");

        //prueba 1:verificar pila vacia
        System.out.println();
        System.out.println("1. Verificar pila vacía");
        System.out.println("¿Está vacía?: " + pila.estaVacia());
        System.out.println("Tamaño: " + pila.getTamanio());

        //prueba 2:insertar elementos
        System.out.println();
        System.out.println("2. Insertar elementos - push");

        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);

        pila.imprimirPila();

        System.out.println("Tamaño: " + pila.getTamanio());
        System.out.println("¿Está vacía?: " + pila.estaVacia());

        //prueba 3:consultar el tope
        System.out.println();
        System.out.println("3. Consultar el tope - peek");
        System.out.println("Tope actual: " + pila.peek());
        System.out.println("Tamaño: " + pila.getTamanio());

        //prueba 4:eliminar un elemento
        System.out.println();
        System.out.println("4. Eliminar elemento - pop");
        System.out.println("Dato eliminado: " + pila.pop());

        pila.imprimirPila();

        System.out.println("Nuevo tope: " + pila.peek());
        System.out.println("Tamaño: " + pila.getTamanio());

        //prueba 5:comprobar el funcionamiento LIFO (el ultimo en entrar es el primero en salir)
        System.out.println();
        System.out.println("5. Comprobar orden LIFO");

        while (!pila.estaVacia()) {
            System.out.println("Dato eliminado: " + pila.pop());
        }

        System.out.println("¿Está vacía?: " + pila.estaVacia());
        System.out.println("Tamaño: " + pila.getTamanio());

        //prueba 6:manejo de excepciones
        System.out.println();
        System.out.println("6. Eliminar de una pila vacía");

        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        System.out.println("=== FIN DE LAS PRUEBAS ===");
        
        
    }
    
}
