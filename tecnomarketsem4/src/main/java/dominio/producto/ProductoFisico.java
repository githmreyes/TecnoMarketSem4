package dominio.producto;

import java.math.BigDecimal;

public class ProductoFisico extends Producto {
    private double pesoKg;
    private double altoCm, anchoCm, largoCm;

    public ProductoFisico(int id, String nombre, BigDecimal precioBase,
                          double pesoKg, double altoCm, double anchoCm, double largoCm) {
        super(id, nombre, precioBase);
        this.pesoKg = pesoKg;
        this.altoCm = altoCm;
        this.anchoCm = anchoCm;
        this.largoCm = largoCm;
    }

    @Override
    public String mostrarDetalle() {
        return "[FÍSICO] " + getNombre() + " | Peso: " + pesoKg + " kg | Dimensiones: "
               + altoCm + "x" + anchoCm + "x" + largoCm + " cm | Precio base: " + getPrecioBase();
    }
}
