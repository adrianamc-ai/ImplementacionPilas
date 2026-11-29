/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas;

/**
 *
 * @author adria
 */
public class Nodo {
    
    // atributos
    private int dato; //va a almacenar el valor entero
    private Nodo sig; //referencia al sig nodo

    // constructor
    public Nodo(int x) {
        dato = x;
        sig = null;
    }

    // get pra obtener dato
    public int getDato() {
        return dato;
    }

    // set oara modificar dato
    public void setDato(int dato) {
        this.dato = dato;
    }

    // obtener siguiente nodo
    public Nodo getSig() {
        return sig;
    }

    // set para modificar siguiente nodo
    public void setSig(Nodo sig) {
        this.sig = sig;
    }
    
}
