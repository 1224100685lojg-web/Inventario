package Productos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Owen_04
 */
public abstract class Producto<T>{
    private String Nombre;
    private double Precio;
    private T Informacion;
    
        public Producto(String Nombre, double Precio, T Informacion) {
        this.Nombre = Nombre;
        this.Precio = Precio;
        this.Informacion = Informacion;
    }


    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }
    
    public T getInformacion() {
        return Informacion;
    }

    public void setInformacion(T Informacion) {
        this.Informacion = Informacion;
    }
    
    public abstract void mostrarDetalles();
        
    
    
}
