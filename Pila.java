/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas;

/**
 *
 * @author adria
 */
public class Pila {
    
    // atributos
    private int tamanio;
    private Nodo tope;

    // constructor donde inicilizo la pila en 0 y el tope es null
    public Pila() {
        tamanio = 0;
        tope = null;
    }

    
     
    // verifica si la pila esta vacia
    //retorna true si esta vacia, false en caso contrario
    
    public boolean estaVacia() {
        if (tope == null) {
            return true;
        } else {
            return false;
        }
    }
    
    //obtiene la cantidad de elementos de la pila
    //returna tamaño de la pila      
    public int getTamanio() {
        return tamanio;
    }

    
    //inserta un nuevo dato en el tope de la pila
    public void push(int dato) {

        //crear el nuevo nodo
        Nodo nuevo = new Nodo(dato);

        //el nuevo nodo apunta al tope actual
        nuevo.setSig(tope);

        //actualizar el tope
        tope = nuevo;

        //aumentar el tamaño
        tamanio++;
    }


    
    //elimina y devuelve el dato del tope de la pila
    public int pop() {

        // verificar si la pila esta vacia y si lo esta muestra IllegalStateException
        if (estaVacia()) {
            throw new IllegalStateException(
                    "La pila está vacía"
            );
        }

        // guardar el nodo que se eliminara
        Nodo eliminado = tope;

        //obtener el dato del nodo
        int dato = eliminado.getDato();

        // y actualizar el tope
        tope = tope.getSig();

        // desconectar el nodo eliminado
        eliminado.setSig(null);

        // y diisminuye el tamaño
        tamanio--;

        // retorna el dato eliminado
        return dato;
    }

    
    
    //Consulta el dato del tope sin eliminarlo
    public int peek() {

        // primero verificar si la pila esta vacia y si lo esta muestra el error
        if (estaVacia()) {
            throw new IllegalStateException(
                    "La pila está vacía"
            );
        }

        //si no retorna el dato del tope
        return tope.getDato();
    }

    
    //imprime los elementos desde el tope hasta el fondo de la pila
    public void imprimirPila() {

        // verificar si la pila está vacía
        if (estaVacia()) {
            System.out.println("La pila está vacía");
            return;
        }

        //crear un nodo auxiliar llamado tope
        Nodo aux = tope;

        System.out.println("TOPE");

        
        //si el aux es diferente de nulo entonces comienza a recorrer todos los nodos
        while (aux != null) {

            System.out.println("[" + aux.getDato() + "]");

            // avanzar al siguiente nodo
            aux = aux.getSig();
        }
        //utilizo la palabra fondo como referncia a que llego al fondo de la pila
        System.out.println("FONDO");
    }
    
}
