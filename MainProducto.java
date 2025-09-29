package Productos;


import java.util.ArrayList;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Owen_04
 */
public class MainProducto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Producto<?>> inventario = new ArrayList<>();

        // Agregar productos
        inventario.add(new Libro("Básico", 299.99, 350));
        inventario.add(new Electronico("Laptop ASUS", 15999.99, "2 años"));
        inventario.add(new Libro("Patrones de Diseño", 499.50, 420));
        inventario.add(new Electronico("Smartphone Samsung", 10999.00, "1 año"));
        inventario.add(new Ropa("Camisa Polo", 799.00, "M"));

        System.out.println("=== Inventario Completo ===");
        for (Producto<?> p : inventario) {
            p.mostrarDetalles();
        }

        System.out.println("\n=== Filtrado ===");
        for (Producto<?> p : inventario) {
            if (p instanceof Libro libro && libro.getInformacion() > 400) {
                libro.mostrarDetalles();
            } else if (p instanceof Electronico e) {
                // Tomamos solo el número de la garantía
                String g = e.getInformacion().split(" ")[0];
                int años = Integer.parseInt(g);
                if (años > 1) {
                    e.mostrarDetalles();
                }
            }
        }
    }
}
