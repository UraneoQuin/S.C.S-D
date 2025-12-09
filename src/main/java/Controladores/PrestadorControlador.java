package Controladores;

import Modelo.Identidades.*;
import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para un controlador de prestador de servicios.
 */
public interface PrestadorControlador {
    /**
     * Registra un nuevo prestador de servicios en el sistema.
     *
     * @return true si el registro fue exitoso, false en caso contrario
     */
    boolean registrarse();

    /**
     * Inicia sesión de un prestador de servicios en el sistema.
     *
     * @return true si el inicio de sesión fue exitoso, false en caso contrario
     */
    boolean iniciarSesion();

    /**
     * Cierra la sesión de un prestador de servicios en el sistema.
     */
    void cerrarSesion();

    /**
     * Edita el perfil de un prestador de servicios.
     *
     * @return Prestador de servicios actualizado
     */
    PrestadorServicios editarPerfil();

    /**
     * Obtiene el perfil del prestador de servicios actual.
     *
     * @return Prestador de servicios actual
     */
    PrestadorServicios verPerfil();

    /**
     * Obtiene la lista de PQR del prestador de servicios actual.
     *
     * @return Lista de PQR
     */
    List<PQR> verMisPQR();

    /**
     * Elimina un PQR.
     */
    void eliminarPQR();

    /**
     * Edita un PQR.
     */
    void editarPQR();

    /**
     * Obtiene la lista de cotizaciones del prestador de servicios actual.
     *
     * @return Lista de cotizaciones
     */
    List<Cotizacion> verMisCotizaciones();

    /**
     * Elimina una cotización.
     */
    void eliminarCotizacion();

    /**
     * Edita una cotización.
     */
    void editarCotizacion();

    /**
     * Obtiene el historial de pagos del prestador de servicios actual.
     *
     * @return Lista de facturas
     */
    List<Factura> verHistorialPagos();

    /**
     * Obtiene la lista de reportes de daño asignados al prestador de servicios.
     *
     * @return Lista de reportes de daño
     */
    List<ReporteDano> verReportesDano();

    /**
     * Acepta un reporte de daño.
     */
    void aceptarReporteDano();

    /**
     * Rechaza un reporte de daño.
     */
    void rechazarReporteDano();

    /**
     * Marca un reporte de daño como en espera.
     */
    void esperarReporteDano();

    /**
     * Reporta a un usuario.
     *
     * @return Reporte creado
     */
    Reportar reportarUsuario();

    /**
     * Elimina un reporte de usuario.
     */
    void eliminarReportarUsuario();

    /**
     * Edita un reporte de usuario.
     */
    void editarReportarUsuario();
}
