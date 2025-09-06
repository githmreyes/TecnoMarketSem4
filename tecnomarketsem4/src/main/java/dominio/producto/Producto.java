package dominio.producto;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Producto {
    private final int id;
    private String nombre;
    private BigDecimal precioBase;

    protected Producto(int id, String nombre, BigDecimal precioBase) {
        if (precioBase == null || precioBase.signum() < 0) {
            throw new IllegalArgumentException("precioBase inválido");
        }
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getPrecioBase() { return precioBase; }
    public void setPrecioBase(BigDecimal precioBase) {
        if (precioBase == null || precioBase.signum() < 0) {
            throw new IllegalArgumentException("precioBase inválido");
        }
        this.precioBase = precioBase;
    }

    public abstract String mostrarDetalle();

    public BigDecimal precioFinal(double impuestoPct, double descuentoPct) {
        BigDecimal base = this.precioBase;
        BigDecimal impuesto = base.multiply(BigDecimal.valueOf(impuestoPct / 100.0));
        BigDecimal conImpuesto = base.add(impuesto);
        BigDecimal descuento = conImpuesto.multiply(BigDecimal.valueOf(descuentoPct / 100.0));
        BigDecimal total = conImpuesto.subtract(descuento);
        return total.max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal aplicarDescuento(double descuentoPct) {
        return precioFinal(0.0, descuentoPct);
    }

    @Override public String toString() { return nombre + " (id=" + id + ")"; }
}
