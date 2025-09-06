package infra;

import dominio.producto.*;
import java.math.BigDecimal;
import java.util.*;

public class RepositorioProductos {
    private final Map<Integer, Producto> porId = new HashMap<>();
    private final Map<String, Producto> porNombre = new HashMap<>();

    public RepositorioProductos() {
        registrar(new ProductoFisico(1, "Teclado Mecánico", new BigDecimal("1499.00"), 0.9, 5, 45, 15));
        registrar(new ProductoFisico(2, "Mouse Gaming", new BigDecimal("799.00"), 0.2, 4, 6, 12));
        registrar(new ProductoDigital(3, "Ebook Java POO", new BigDecimal("299.00"), 25, "Licencia personal"));
        registrar(new ProductoDigital(4, "Curso POO Online", new BigDecimal("1299.00"), 0, "Acceso 12 meses"));
    }

    public void registrar(Producto p) {
        porId.put(p.getId(), p);
        porNombre.put(p.getNombre().toLowerCase(Locale.ROOT), p);
    }

    public Optional<Producto> buscarPorId(int id) { return Optional.ofNullable(porId.get(id)); }
    public Optional<Producto> buscarPorNombre(String nombre) {
        return Optional.ofNullable(porNombre.get(nombre.toLowerCase(Locale.ROOT)));
    }
}
