package com.mycompany.gestioninventariojava.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

public class InventarioTest {

    @Test
    public void agregar_y_buscarPorCodigo() {
        Inventario inv = new Inventario();
        inv.agregarProducto(new Producto("A1", "Mouse", "", 1000.0, 3));

        Optional<Producto> ok = inv.buscarPorCodigo("A1");
        Assertions.assertTrue(ok.isPresent(), "Debe encontrar A1");

        Optional<Producto> no = inv.buscarPorCodigo("ZZ");
        Assertions.assertFalse(no.isPresent(), "No debe encontrar ZZ");
    }

    @Test
    public void actualizarPrecio_y_stock() {
        Inventario inv = new Inventario();
        inv.agregarProducto(new Producto("A1", "Mouse", "", 1000.0, 3));

        boolean okPrecio = inv.actualizarPrecio("A1", 1500.0);
        boolean okStock  = inv.actualizarStock("A1", 8);

        Assertions.assertTrue(okPrecio, "Fallo actualizarPrecio");
        Assertions.assertTrue(okStock, "Fallo actualizarStock");

        Producto p = inv.buscarPorCodigo("A1").get();
        Assertions.assertEquals(1500.0, p.getPrecio(), 1e-9, "Precio no actualizado");
        Assertions.assertEquals(8, p.getStock(), "Stock no actualizado");
    }

    @Test
    public void eliminar_existente_e_inexistente() {
        Inventario inv = new Inventario();
        inv.agregarProducto(new Producto("A1", "Mouse", "", 1000.0, 3));

        Assertions.assertTrue(inv.eliminarProducto("A1"), "Debio eliminar A1");
        Assertions.assertFalse(inv.eliminarProducto("A1"), "No debe eliminar de nuevo A1");
        Assertions.assertFalse(inv.eliminarProducto("ZZ"), "No debe eliminar ZZ (no existe)");
    }

    @Test
    public void buscarPorNombre_casos_simples() {
        Inventario inv = new Inventario();
        inv.agregarProducto(new Producto("A1", "Mouse Inalambrico", "", 1000.0, 3));
        inv.agregarProducto(new Producto("B2", "Teclado", "", 2000.0, 2));

        List<Producto> r1 = inv.buscarPorNombre("mouse");
        Assertions.assertEquals(1, r1.size(), "Debe encontrar 1 producto con 'mouse'");

        List<Producto> r2 = inv.buscarPorNombre("xxx");
        Assertions.assertTrue(r2.isEmpty(), "No debe haber resultados con 'xxx'");
    }

    @Test
    public void listarTodos_devuelve_copia() {
        Inventario inv = new Inventario();
        inv.agregarProducto(new Producto("A1", "Mouse", "", 1000.0, 3));

        List<Producto> lista = inv.listarTodos();
        int antes = lista.size();

        inv.agregarProducto(new Producto("B2", "Teclado", "", 2000.0, 1));

        Assertions.assertEquals(antes, lista.size(),
                "La lista devuelta no debe cambiar (se debe devolver una copia)");
    }
}
