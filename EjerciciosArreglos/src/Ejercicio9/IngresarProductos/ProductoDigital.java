package Ejercicio9.IngresarProductos;

import javax.swing.*;

public class ProductoDigital {
    private String nombre;
    private double precio=0;
    private int stock=0;

    public ProductoDigital(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }
    public int getStock() {
        return stock;
    }

    public void setPrecio(double precio) {
        if(precio>0) {
            this.precio = precio;
        }else{
            System.out.println("El precio debe ser positivo ");
        }
    }

    public void setStock(int stock) {
        if(stock>0) {
            this.stock = stock;
        }else{
            System.out.println("El stock debe ser positivo ");
        }

    }

    public void mostrarInfo(){
        System.out.println("El nombre del producto es: "+nombre);
        System.out.println("El precio del producto es: "+precio);
        System.out.println("El stock del producto es: "+stock);
    }
}
