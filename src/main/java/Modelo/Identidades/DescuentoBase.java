package Modelo.Identidades;

/**
 * Implementación básica de un descuento con un valor fijo.
 */
public class DescuentoBase implements ValorDescuento {

    @Override
    public float getPorcentaje() {
        return 0.05f; // 5% de descuento base
    }

    @Override
    public String getDescripcion() {
        return "Descuento base";
    }
}
