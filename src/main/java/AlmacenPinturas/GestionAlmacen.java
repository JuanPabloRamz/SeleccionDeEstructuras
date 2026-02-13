/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AlmacenPinturas;

import java.util.Stack;

public class GestionAlmacen {
    public static void main(String[] args) {
        // Creamos la Pila para los botes de pintura
        Stack<BotePintura> estante = new Stack<>();

        // 1. Agregar 4 colores diferentes al estante (Push)
        System.out.println("Agregando botes al estante....");
        estante.push(new BotePintura("Rojo", "Comex"));
        estante.push(new BotePintura("Azul", "Sherwin-Williams"));
        estante.push(new BotePintura("Verde", "Behr"));
        estante.push(new BotePintura("Amarillo", "Sayer"));
        System.out.println("Se han agregado 4 botes.\n");

        // 2. Consultar el color a usar sin quitarlo (Peek)
        if (!estante.isEmpty()) {
            System.out.println("Siguiente color disponible para usar: " + estante.peek());
        }

        System.out.println("\n Comenzando a pintar.....");

        // 3. Simular la acción de pintar hasta que el estante esté vacío (Pop)
        while (!estante.isEmpty()) {
            BotePintura boteUsado = estante.pop();
            System.out.println("Usando y retirando: " + boteUsado);
        }

        System.out.println("\nEl estante está vacío.");
    }
}
