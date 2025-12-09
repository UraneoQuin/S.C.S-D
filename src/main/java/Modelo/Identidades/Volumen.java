package Modelo.Identidades;

/**
 * Decorador que aplica descuentos adicionales según el volumen de compra.
 */
public class Volumen extends DescuentoDecorator {
    private ValorDescuento valorDescuento;

    /**
     * Constructor para la clase Volumen.
     * 
     * @param valorDescuento Descuento base a decorar
     */
    public Volumen(ValorDescuento valorDescuento) {
        super(valorDescuento);
        this.valorDescuento = valorDescuento;
    }

    @Override
    public String getDescripcion() {
        return valorDescuento.getDescripcion() + " + Volumen";
    }

    /**
     * Calcula el porcentaje para volumen normal.
     * 
     * @return Porcentaje de descuento para volumen normal
     */
    public float porcentajeTNormal() {
        return valorDescuento.getPorcentaje() + 0.04f; // 4% adicional
    }

    /**
     * Calcula el porcentaje para volumen mediano.
     * 
     * @return Porcentaje de descuento para volumen mediano
     */
    public float porcentajeTMediano() {
        return valorDescuento.getPorcentaje() + 0.1f; // 10% adicional
    }

    /**
     * Calcula el porcentaje para volumen grande.
     * 
     * @return Porcentaje de descuento para volumen grande
     */
    public float porcentajeTGrande() {
        return valorDescuento.getPorcentaje() + 0.15f; // 15% adicional
    }

    /**
     * Calcula el porcentaje para volumen muy grande.
     * 
     * @return Porcentaje de descuento para volumen muy grande
     */
    public float porcentajeTMGrande() {
        return valorDescuento.getPorcentaje() + 0.2f; // 20% adicional
    }

    @Override
    public float getPorcentaje() {
        return valorDescuento.getPorcentaje();
    }
}
