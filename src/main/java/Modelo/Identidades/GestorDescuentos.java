package Modelo.Identidades;

/**
 * Interfaz que define las operaciones disponibles para un gestor de descuentos.
 */
public interface GestorDescuentos {
    /**
     * Aplica el descuento base.
     */
    void aplicarDescuentoBase();

    /**
     * Aplica un descuento según la temporada.
     *
     * @param tipoTemporada Tipo de temporada (BAJA, MEDIA, ALTA)
     */
    void aplicarDescuentoTemporada(String tipoTemporada);

    /**
     * Aplica un descuento según el volumen.
     *
     * @param tipoVolumen Tipo de volumen (NORMAL, MEDIANO, GRANDE, MUY_GRANDE)
     */
    void aplicarDescuentoVolumen(String tipoVolumen);

    /**
     * Calcula el descuento para un precio base.
     *
     * @param precioBase Precio base sobre el que aplicar el descuento
     * @return Resultado del descuento aplicado
     */
    ResultadoDescuento calcularDescuento(float precioBase);

    /**
     * Reinicia los descuentos al descuento base.
     */
    void reiniciarDescuentos();
}
