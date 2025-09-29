package Productos;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Owen_04
 */
public class Libro extends Producto <Integer>  {
    
    public Libro(String nombre, double precio, Integer paginas) {
        super(nombre, precio, paginas);
    }

    public void mostrarDetalles() {
        System.out.println("Libro: " + getNombre() +
                " | Precio: $" + getPrecio() +
                " | Páginas: " + getInformacion());
    }


}