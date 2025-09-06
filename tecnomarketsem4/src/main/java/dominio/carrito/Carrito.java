package dominio.carrito;

import dominio.producto.Producto;
import infra.RepositorioProductos;

import java.math.BigDecimal;
import java.util.*;

public class Carrito {
    private final Map<Producto, Integer> items = new LinkedHashMap<>();
    private final RepositorioProductos repo;

    public Carrito(RepositorioProductos repo) { this.repo = repo; }

    public void agregarProducto(int id, int cantidad) {
        Producto p = repo.buscarPorId(id).orElseThrow(() -> new NoSuchElementException("No existe id=" + id));
        agregarProducto(p, cantidad);
    }

    public void agregarProducto(Producto p, int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad inválida");
        items.merge(p, cantidad, Integer::sum);
    }

    public void agregarProducto(String nombre, double precio, String tipo, int cantidad) {
        Producto p = repo.buscarPorNombre(nombre)
            .orElseThrow(() -> new NoSuchElementException("No existe producto con nombre=" + nombre));
        boolean esFisico = p.getClass().getSimpleName().toUpperCase(Locale.ROOT).contains("FISICO");
        if (tipo.equalsIgnoreCase("FISICO") != esFisico) {
            throw new IllegalArgumentException("Tipo declarado no coincide con el repositorio");
        }
        agregarProducto(p, cantidad);
    }

    public BigDecimal total(double impuestoPct, double descuentoPct) {
        return items.entrySet().stream()
            .map(e -> e.getKey().precioFinal(impuestoPct, descuentoPct).multiply(BigDecimal.valueOf(e.getValue())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<String> listarItems() {
        List<String> out = new ArrayList<>();
        items.forEach((p, c) -> out.add(p.mostrarDetalle() + " | Cant: " + c));
        return out;
    }

    public void removerProducto(Producto p) { items.remove(p); }
    public boolean estaVacio() { return items.isEmpty(); }
}
