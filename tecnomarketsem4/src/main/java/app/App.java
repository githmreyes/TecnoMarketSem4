package app;

import dominio.carrito.Carrito;
import infra.RepositorioProductos;

public class App {
    public static void main(String[] args) {
        var repo = new RepositorioProductos();
        var carrito = new Carrito(repo);

        carrito.agregarProducto(1, 2);
        carrito.agregarProducto(3, 1);

        var pMouse = repo.buscarPorId(2).orElseThrow();
        carrito.agregarProducto(pMouse, 3);

        carrito.agregarProducto("Curso POO Online", 1299.00, "DIGITAL", 1);

        System.out.println("== Items del carrito ==");
        carrito.listarItems().forEach(System.out::println);

        var total = carrito.total(15.0, 5.0);
        System.out.println("== Total (15% impuesto, 5% desc.) = " + total);
    }
}
