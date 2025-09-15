
package com.mycompany.gestioninventariojava.model;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface IExportadorInforme {
    void exportar(List<Producto> productos, Path destino) throws IOException;
}
