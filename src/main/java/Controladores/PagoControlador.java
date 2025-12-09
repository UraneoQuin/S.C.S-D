package Controladores;

import Modelo.Identidades.*;
import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para un controlador de pagos.
 */
public interface PagoControlador {
    /**
     * Marca un pago como realizado.
     *
     * @param tarjeta Tarjeta con la que se realizó el pago
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean pagoRealizado(TarjetaCredito tarjeta);

    /**
     * Marca un pago como fallido.
     *
     * @param tarjeta Tarjeta con la que se intentó realizar el pago
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean pagoFallido(TarjetaCredito tarjeta);

    /**
     * Marca un pago como cancelado.
     *
     * @param tarjeta Tarjeta asociada al pago cancelado
     */
    void pagoCancelado(TarjetaCredito tarjeta);

    /**
     * Marca un pago como en curso.
     *
     * @param tarjeta Tarjeta asociada al pago en curso
     */
    void pagoEnCurso(TarjetaCredito tarjeta);

    /**
     * Retiene el crédito de una tarjeta.
     *
     * @param tarjeta Tarjeta a retener
     */
    void retenerCredito(TarjetaCredito tarjeta);

    /**
     * Cancela la retención de crédito de una tarjeta.
     *
     * @param tarjeta Tarjeta a liberar
     */
    void cancelarRetencion(TarjetaCredito tarjeta);

    /**
     * Genera una factura.
     *
     * @param factura Datos para la factura a generar
     * @return Factura generada
     */
    Factura generarFactura(Factura factura);

    /**
     * Guarda una factura en el sistema.
     *
     * @param factura Factura a guardar
     */
    void guardarFactura(Factura factura);

    /**
     * Elimina una factura del sistema.
     *
     * @param factura Factura a eliminar
     */
    void eliminarFactura(Factura factura);

    /**
     * Obtiene una factura específica.
     *
     * @param factura Datos para identificar la factura
     * @return Factura encontrada
     */
    Factura verFactura(Factura factura);

    /**
     * Obtiene la lista de todas las facturas.
     *
     * @return Lista de facturas
     */
    List<Factura> verFacturas();
}
