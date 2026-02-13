/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TrenLogistico;

public class Vagon {
    private String tipoCarga;
    private double peso;

    public Vagon(String tipoCarga, double peso) {
        this.tipoCarga = tipoCarga;
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "[Carga: " + tipoCarga + " | Peso: " + peso + "t]";
    }
}
