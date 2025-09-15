
package com.mycompany.gestioninventariojava.app;

import com.mycompany.gestioninventariojava.model.*;
import java.io.IOException;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** UI de consola: orquesta operaciones del inventario */
public class MenuPrincipal {
    private final Inventario inventario = new Inventario();
    private final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Locale.setDefault(Locale.ROOT); // formateos consistentes
        new MenuPrincipal().run();
    }

    public void run() {
        int op;
        do {
            mostrarMenu();
            op = leerEntero("Opción: ");
            switch (op) {
                case 1 -> agregar();
                case 2 -> actualizar();
                case 3 -> eliminar();
                case 4 -> buscar();
                case 5 -> listar();
                case 6 -> generarInforme();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n=== Gestión de Inventario ===");
        System.out.println("1) Agregar producto");
        System.out.println("2) Actualizar (precio/stock)");
        System.out.println("3) Eliminar producto");
        System.out.println("4) Buscar (código / nombre / descripción)");
        System.out.println("5) Listar todos");
        System.out.println("6) Generar informe CSV");
        System.out.println("0) Salir");
    }

    private int leerEntero(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            System.out.print("Número inválido. Intenta otra vez: ");
            sc.next();
        }
        int v = sc.nextInt();
        sc.nextLine();                  // consumir fin de línea
        return v;
    }

    private double leerDouble(String msg) {
        System.out.print(msg);
        while (!sc.hasNextDouble()) {
            System.out.print("Número inválido. Intenta otra vez: ");
            sc.next();
        }
        double v = sc.nextDouble();
        sc.nextLine();
        return v;
    }

    private String leerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private void agregar() {
        try {
            String codigo = leerTexto("Código: ");
            String nombre = leerTexto("Nombre: ");
            String descr  = leerTexto("Descripción: ");
            double precio = leerDouble("Precio (>0): ");
            int stock     = leerEntero("Stock (>=0): ");
            Producto p = new Producto(codigo, nombre, descr, precio, stock);
            inventario.agregarProducto(p);
            System.out.println("Producto agregado.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void actualizar() {
        String codigo = leerTexto("Código del producto a actualizar: ");
        System.out.println("1) Precio  2) Stock");
        int tipo = leerEntero("¿Qué deseas actualizar? ");
        switch (tipo) {
            case 1 -> {
                double nuevo = leerDouble("Nuevo precio (>0): ");
                boolean ok = inventario.actualizarPrecio(codigo, nuevo);
                System.out.println(ok ? "Precio actualizado." : "Producto no encontrado.");
            }
            case 2 -> {
                int nuevo = leerEntero("Nuevo stock (>=0): ");
                boolean ok = inventario.actualizarStock(codigo, nuevo);
                System.out.println(ok ? "Stock actualizado." : "Producto no encontrado.");
            }
            default -> System.out.println("Opción inválida.");
        }
    }

    private void eliminar() {
        String codigo = leerTexto("Código a eliminar: ");
        boolean ok = inventario.eliminarProducto(codigo);
        System.out.println(ok ? "Eliminado." : "No existe un producto con ese código.");
    }

    private void buscar() {
        System.out.println("1) Por código  2) Por nombre  3) Por descripción");
        int tipo = leerEntero("Tipo de búsqueda: ");
        switch (tipo) {
            case 1 -> {
                String codigo = leerTexto("Código: ");
                inventario.buscarPorCodigo(codigo)
                        .ifPresentOrElse(
                                p -> System.out.println(p),
                                () -> System.out.println("No encontrado."));
            }
            case 2 -> {
                String nombre = leerTexto("Nombre (contiene): ");
                List<Producto> res = inventario.buscarPorNombre(nombre);
                res.forEach(System.out::println);
                if (res.isEmpty()) System.out.println("Sin resultados.");
            }
            case 3 -> {
                String desc = leerTexto("Descripción (contiene): ");
                List<Producto> res = inventario.buscarPorDescripcion(desc);
                res.forEach(System.out::println);
                if (res.isEmpty()) System.out.println("Sin resultados.");
            }
            default -> System.out.println("Opción inválida.");
        }
    }

    private void listar() {
        List<Producto> todos = inventario.listarTodos();
        if (todos.isEmpty()) { System.out.println("Inventario vacío."); return; }
        todos.forEach(System.out::println);
    }

    private void generarInforme() {
        String ruta = leerTexto("Ruta del CSV (ej.: ./informe.csv): ");
        Path p = Paths.get(ruta);
        try {
            inventario.generarInforme(new ExportadorCSV(), p);
            System.out.println("Informe generado en: " + p.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error al generar informe: " + e.getMessage());
        }
    }
}