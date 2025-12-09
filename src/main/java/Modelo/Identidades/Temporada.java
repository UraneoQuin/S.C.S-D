package Modelo.Identidades;


/**
 * Decorador que aplica descuentos adicionales según la temporada.
 */
public class Temporada extends DescuentoDecorator {
    private ValorDescuento valorDescuento;

    /**
     * Constructor para la clase Temporada.
     *
     * @param valorDescuento Descuento base a decorar
     */
    public Temporada(ValorDescuento valorDescuento) {
        super(valorDescuento);
        this.valorDescuento = valorDescuento;
    }

    @Override
    public String getDescripcion() {
        return valorDescuento.getDescripcion() + " + Temporada";
    }

    /**
     * Calcula el porcentaje para temporada baja.
     *
     * @return Porcentaje de descuento para temporada baja
     */
    public float porcentajeTemporadaB() {
        return valorDescuento.getPorcentaje() + 0.3f; // 30% adicional
    }

    /**
     * Calcula el porcentaje para temporada media.
     *
     * @return Porcentaje de descuento para temporada media
     */
    public float porcentajeTemporadaM() {
        return valorDescuento.getPorcentaje() + 0.15f; // 15% adicional
    }



    public float porcentajeTemporaA() {
        return valorDescuento.getPorcentaje() + 0.05f; // 5% adicional
    }

    @Override
    public float getPorcentaje() {
        return valorDescuento.getPorcentaje();
    }
}
