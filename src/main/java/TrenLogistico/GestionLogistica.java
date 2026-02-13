/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TrenLogistico;

import java.util.LinkedList;
import java.util.ListIterator;

public class GestionLogistica {
    public static void main(String[] args) {
        // La LinkedList en Java es, por definición, doblemente enlazada
        LinkedList<Vagon> tren = new LinkedList<>();

        // 1. Agregar vagones en ambos extremos
        tren.addFirst(new Vagon("Maquinaria", 50.5)); // Al principio
        tren.addLast(new Vagon("Granos", 30.0));      // Al final
        tren.addFirst(new Vagon("Combustible", 40.2)); 
        
        // 2. Insertar un vagón en una posición específica (índice 2)
        tren.add(2, new Vagon("EMERGENCIA (Víveres)", 10.0));

        // 3. Recorrer de principio a fin (Inspección hacia atrás)
        System.out.println("Inspección: Locomotora -> Final");
        for (Vagon v : tren) {
            System.out.println("Vagón: " + v);
        }

        // Recorrer de fin a principio (Inspección hacia adelante)
        System.out.println("\n Inspección: Final -> Locomotora");
        ListIterator<Vagon> it = tren.listIterator(tren.size());
        while (it.hasPrevious()) {
            System.out.println("Vagón: " + it.previous());
        }

        // 4. Eliminar el vagón frontal y el trasero
        System.out.println("\n Desenganchando extremos.....");
        System.out.println("Eliminado frontal: " + tren.removeFirst());
        System.out.println("Eliminado trasero: " + tren.removeLast());

        System.out.println("\nFormación final del tren: " + tren.size() + " vagones restantes.");
    }
}
