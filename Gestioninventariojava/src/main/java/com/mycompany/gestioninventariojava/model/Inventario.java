
package com.mycompany.gestioninventariojava.model;

import java.io.IOException;
import java.nio.file.Path;      // Modela ruta sin la necesidad de separadores
import java.util.*;             // Implementa todas las clases e interfaces públicas del paquete

/** Lógica de negocio sobre el producto */
public class Inventario {
    private final Map<String, Producto> productos = new HashMap<>();
    
    public void agregarProducto(Producto producto) {
        if (producto == null) throw new IllegalArgumentException("Producto null");
        productos.put(producto.getCodigo(), producto);      // Reemplaza si ya existe
    }
    
    public boolean eliminarProducto(String codigo) {
        if (codigo == null || codigo.isBlank()) return false;
        return productos.remove(codigo) != null;
    }
    
    public Optional<Producto> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) return Optional.empty();
        return Optional.ofNullable(productos.get(codigo));
    }
    
    public List<Producto> buscarPorNombre(String texto) {
        String t = (texto == null ? "" : texto).toLowerCase(Locale.ROOT); // Normaliza texto antes de comparar o buscar
        List<Producto> out = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getNombre().toLowerCase(Locale.ROOT).contains(t)) out.add(p);
        }
        return out;
    }
    
    public List<Producto> buscarPorDescripcion(String texto) {
        String t = (texto == null ? "" : texto).toLowerCase(Locale.ROOT);
        List<Producto> out = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getDescripcion().toLowerCase(Locale.ROOT).contains(t)) out.add(p);
        }
        return out;
    }
    
    public boolean actualizarPrecio(String codigo, double nuevoPrecio) {
        Optional<Producto> op = buscarPorCodigo(codigo);
        if (op.isEmpty()) return false;
        op.get().actualizarPrecio(nuevoPrecio);
        return true;
    }
    
    public boolean actualizarStock(String codigo, int nuevoStock) {
        Optional<Producto> op = buscarPorCodigo(codigo);
        if (op.isEmpty()) return false;
        op.get().setStock(nuevoStock);
        return true;
    }
    
    public List<Producto> listarTodos() { return new ArrayList<>(productos.values()); }
    
    /* Integración (exportar informe) */
    public void generarInforme(IExportadorInforme exportador, Path destino) throws IOException {
        exportador.exportar(listarTodos(), destino);
    }
}
