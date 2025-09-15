
package com.mycompany.gestioninventariojava.model;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

/** Implementación de exportación a CSV */
public class ExportadorCSV implements IExportadorInforme {

    @Override
    public void exportar(List<Producto> productos, Path destino) throws IOException {
        if (destino == null) throw new IllegalArgumentException("destino null");
        try (BufferedWriter bw = Files.newBufferedWriter(destino)) {
            bw.write("codigo,nombre,descripcion,precio,stock\n");
            for (Producto p : productos) {
                bw.write(String.format(Locale.ROOT, "%s,%s,%s,%.2f,%d%n",
                        csv(p.getCodigo()), csv(p.getNombre()), csv(p.getDescripcion()),
                        p.getPrecio(), p.getStock()));
            }
        }
    }

    private String csv(String s) {
        if (s == null) return "";
        String v = s.replace("\"", "\"\"");
        if (v.contains(",") || v.contains("\n")) return "\"" + v + "\"";
        return v;
    }
}