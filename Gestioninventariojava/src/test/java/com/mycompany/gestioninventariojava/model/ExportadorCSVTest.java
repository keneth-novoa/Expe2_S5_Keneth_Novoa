package com.mycompany.gestioninventariojava.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ExportadorCSVTest {

    @Test
    public void generarCSV_creaArchivoBasico() throws Exception {
        Inventario inv = new Inventario();
        inv.agregarProducto(new Producto("A1", "Mouse", "inalambrico", 9990.0, 10));
        inv.agregarProducto(new Producto("B2", "Teclado", "mecanico", 25990.0, 5));

        // Crear archivo temporal en vez de ruta fija
        Path csv = Files.createTempFile("informe_prueba", ".csv");

        try {
            inv.generarInforme(new ExportadorCSV(), csv);

            // Verificaciones mínimas
            Assertions.assertTrue(Files.exists(csv), "Debe existir el archivo CSV");
            Assertions.assertTrue(Files.size(csv) > 0L, "Archivo no debe estar vacío");

            List<String> lineas = Files.readAllLines(csv);
            Assertions.assertFalse(lineas.isEmpty(), "Debe tener contenido");

            // Trim para evitar problemas con saltos de línea (\r\n vs \n)
            String encabezado = lineas.get(0).trim();
            Assertions.assertEquals("codigo,nombre,descripcion,precio,stock", encabezado);
        } finally {
            // Limpiar archivo después de la prueba
            try { Files.deleteIfExists(csv); } catch (Exception ignored) {}
        }
    }
}
