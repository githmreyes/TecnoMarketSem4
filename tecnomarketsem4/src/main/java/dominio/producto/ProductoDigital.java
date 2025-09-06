package dominio.producto;

import java.math.BigDecimal;

public class ProductoDigital extends Producto {
    private double tamanoMB;
    private String licencia;

    public ProductoDigital(int id, String nombre, BigDecimal precioBase,
                           double tamanoMB, String licencia) {
        super(id, nombre, precioBase);
        this.tamanoMB = tamanoMB;
        this.licencia = licencia;
    }

    @Override
    public String mostrarDetalle() {
        return "[DIGITAL] " + getNombre() + " | Tamaño: " + tamanoMB + " MB | Licencia: "
               + licencia + " | Precio base: " + getPrecioBase();
    }
}
