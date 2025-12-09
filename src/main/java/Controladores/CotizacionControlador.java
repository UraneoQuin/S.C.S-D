package Controladores;

import Modelo.Identidades.Cotizacion;
import Modelo.Identidades.DatosServicio;

import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para un controlador de cotizaciones.
 */
public interface CotizacionControlador {
    /**
     * Crea una nueva cotización basada en los datos de servicio proporcionados.
     *
     * @param datos Datos del servicio para la cotización
     * @return Cotización creada
     */
    Cotizacion crearCotizacion(DatosServicio datos);

    /**
     * Actualiza el estado de una cotización.
     *
     * @param estado Nuevo estado de la cotización
     */
    void actualizarEstado(String estado);

    /**
     * Calcula el total de una cotización considerando todos los servicios y descuentos.
     */
    void calcularTotal();

    /**
     * Obtiene la lista de todas las cotizaciones.
     *
     * @return Lista de cotizaciones
     */
    List<Cotizacion> listarCotizaciones();
}