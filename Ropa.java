/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

/**
 *
 * @author Owen_04
 */
public class Ropa extends Producto<String> {
    public Ropa(String Nombre, double Precio, String Talla) {
        super(Nombre, Precio, Talla);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Ropa: " + getNombre() +
                " | Precio: $" + getPrecio() +
                " | Talla: " + getInformacion());
    }
}
