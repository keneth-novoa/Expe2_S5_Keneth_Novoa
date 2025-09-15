package com.mycompany.gestioninventariojava.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProductoTest {

    @Test
    public void crearProducto_ok() {
        Producto p = new Producto("A1", "Mouse", "inalambrico", 9990.0, 10);

        Assertions.assertEquals("A1", p.getCodigo(), "Codigo incorrecto");
        Assertions.assertEquals("Mouse", p.getNombre(), "Nombre incorrecto");
        Assertions.assertEquals(9990.0, p.getPrecio(), 1e-9, "Precio incorrecto");
        Assertions.assertEquals(10, p.getStock(), "Stock incorrecto");
    }

    @Test
    public void actualizarPrecio_valido() {
        Producto p = new Producto("A1", "Mouse", "", 1000.0, 1);
        p.actualizarPrecio(1500.0);

        Assertions.assertEquals(1500.0, p.getPrecio(), 1e-9, "Precio no actualizado");
    }

    @Test
    public void actualizarPrecio_invalido_debe_lanzar() {
        Producto p = new Producto("A1", "Mouse", "", 1000.0, 1);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> p.actualizarPrecio(0.0),
                "Debe lanzar IllegalArgumentException con precio 0");

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> p.actualizarPrecio(-5.0),
                "Debe lanzar IllegalArgumentException con precio negativo");
    }

    @Test
    public void stock_no_puede_ser_negativo() {
        Producto p = new Producto("A1", "Mouse", "", 1000.0, 1);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> p.setStock(-1),
                "Debe lanzar IllegalArgumentException con stock negativo");
    }
}
