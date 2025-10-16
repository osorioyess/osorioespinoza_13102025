/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package osorioespinoza_13102025;

/**
 *
 * @author yesspc
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Nodo primer_nodo = new Nodo(50);
        Nodo segundo_nodo = new Nodo(80);
        Nodo tercer_nodo = new Nodo(90);
        
        System.out.println(primer_nodo);
        System.out.println(segundo_nodo);
        System.out.println(tercer_nodo);
        
        primer_nodo.siguiente = segundo_nodo;
        segundo_nodo.siguiente = tercer_nodo;
        
        Nodo actual = primer_nodo;
        
        while(actual != null)
        {
            System.out.print(actual.data+" -> ");
            actual = actual.siguiente;
            
        }
        System.out.println("null");
        
        System.out.println();
        System.out.println("-------------------------");
        System.out.println();
        
        ListaEnlazada mi_lista = new ListaEnlazada();
        
        mi_lista.agregarAlinicio(10);
        mi_lista.agregarAlFinal(100);
        
        mi_lista.mostrar();
    }
    
}