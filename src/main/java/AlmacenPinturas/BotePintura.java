/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AlmacenPinturas;

public class BotePintura {
    private String color;
    private String marca;

    public BotePintura(String color, String marca) {
        this.color = color;
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Bote [Color: " + color + ", Marca: " + marca + "]";
    }

    // Getters por si se necesitan
    public String getColor() { return color; }
}
