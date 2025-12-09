package Modelo.Identidades;

/**
 * Interfaz que define las operaciones para un valor de descuento.
 */
public interface ValorDescuento {
    /**
     * Obtiene la descripción del descuento.
     * 
     * @return Descripción del descuento
     */
    String getDescripcion();

    /**
     * Obtiene el porcentaje de descuento.
     * 
     * @return Porcentaje de descuento como un valor decimal (por ejemplo, 0.05 para 5%)
     */
    float getPorcentaje();
}
