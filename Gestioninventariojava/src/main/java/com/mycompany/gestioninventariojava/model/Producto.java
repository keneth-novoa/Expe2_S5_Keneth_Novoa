
package com.mycompany.gestioninventariojava.model;

import java.util.Objects;

/** Entidad de inventario */

public class Producto {
    private String codigo, nombre, descripcion;
    private double precio;
    private int stock;
    
    public Producto(String codigo, String nombre, String descripcion, double precio, int stock) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("Código vacío");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío");
        if (precio <= 0) throw new IllegalArgumentException("precio debe ser > 0");
        if (stock < 0) throw new IllegalArgumentException("Stock no puede ser negativo");
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }
    
    /* Regla mínima */
    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio <= 0) throw new IllegalArgumentException("Precio debe ser > 0");
        this.precio = nuevoPrecio;
    }
    
    /* Getters y setters */
    public String getCodigo() { return codigo; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío");
        this.nombre = nombre;
    }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { 
        this.descripcion = (descripcion != null ? descripcion : "");
    }
    
    public double getPrecio() { return precio; }
    
    public int getStock() { return stock; }
    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock no puede ser negativo");
        this.stock = stock;
    }
    
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto p)) return false;
        return codigo.equals(p.codigo);
    }
    
    @Override public int hashCode() { return Objects.hash(codigo); }
    
    @Override public String toString() {
        return String.format("[%s] %s: %s | $%.2f | stock=%d",
                codigo, nombre, descripcion, precio, stock);
    }
}
