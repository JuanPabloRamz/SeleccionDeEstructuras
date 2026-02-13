/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PeajeAutopista;

import java.util.LinkedList;
import java.util.Queue;

public class ControlPeaje {
    public static void main(String[] args) {
        // Creamos la Cola para los vehículos
        Queue<Vehiculo> filaPeaje = new LinkedList<>();

        // 1. Registrar la llegada de 5 vehículos (Enqueue / add)
        System.out.println("Registrando llegada de vehículos......");
        filaPeaje.add(new Vehiculo("ABC-123", "Toyota Corolla"));
        filaPeaje.add(new Vehiculo("XYZ-987", "Honda Civic"));
        filaPeaje.add(new Vehiculo("LMN-456", "Ford F-150"));
        filaPeaje.add(new Vehiculo("GHI-789", "Chevrolet Aveo"));
        filaPeaje.add(new Vehiculo("JKR-001", "Tesla Model 3"));
        System.out.println("5 vehículos han ingresado a la fila.\n");

        // 2. Mostrar el vehículo que está justo frente a la cabina (Peek)
        if (!filaPeaje.isEmpty()) {
            System.out.println("Vehículo al frente para pagar: " + filaPeaje.peek());
        }

        System.out.println("\n Iniciando cobro y salida.......");

        // 3. Realizar el cobro y dar salida uno por uno (Dequeue / poll)
        while (!filaPeaje.isEmpty()) {
            Vehiculo saliendo = filaPeaje.poll();
            System.out.println("Cobro realizado. Saliendo: " + saliendo);
        }

        System.out.println("\nTodos los vehículos han pasado el peaje.");
    }
}
