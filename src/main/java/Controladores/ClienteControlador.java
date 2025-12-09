package Controladores;

import Modelo.Identidades.*;

import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para un controlador de cliente.
 */
public interface ClienteControlador {
    /**
     * Registra un nuevo cliente en el sistema.
     *
     * @param cliente Cliente a registrar
     * @return true si el registro fue exitoso, false en caso contrario
     */
    boolean registrarse(Cliente cliente);

    /**
     * Inicia sesión de un cliente en el sistema.
     *
     * @param cliente Cliente que intenta iniciar sesión
     * @return true si el inicio de sesión fue exitoso, false en caso contrario
     */
    boolean iniciarSesion(Cliente cliente);

    /**
     * Cierra la sesión de un cliente en el sistema.
     *
     * @param cliente Cliente que cierra sesión
     */
    void cerrarSesion(Cliente cliente);

    /**
     * Edita el perfil de un cliente.
     *
     * @param cliente Cliente con los datos actualizados
     * @return Cliente actualizado
     */
    Cliente editarPerfil(Cliente cliente);

    /**
     * Obtiene el perfil del cliente actual.
     *
     * @return Cliente actual
     */
    Cliente verPerfil();

    /**
     * Obtiene la lista de postulaciones del cliente actual.
     *
     * @return Lista de postulaciones
     */
    List<Postulacion> verMisPostulaciones();

    /**
     * Elimina una postulación.
     *
     * @param postulacion Postulación a eliminar
     */
    void eliminarPostulacion(Postulacion postulacion);

    /**
     * Edita una postulación.
     *
     * @param postulacion Postulación a editar
     */
    void editarPostulacion(Postulacion postulacion);

    /**
     * Obtiene la lista de PQR del cliente actual.
     *
     * @return Lista de PQR
     */
    List<PQR> verMisPQR();

    /**
     * Elimina un PQR.
     *
     * @param pqr PQR a eliminar
     */
    void eliminarPQR(PQR pqr);

    /**
     * Edita un PQR.
     *
     * @param pqr PQR a editar
     * @return PQR editado
     */
    PQR editarPQR(PQR pqr);

    /**
     * Obtiene la lista de cotizaciones.
     *
     * @return Lista de cotizaciones
     */
    List<Cotizacion> verCotizaciones();

    /**
     * Acepta una cotización.
     *
     * @param cotizacion Cotización a aceptar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean aceptarCotizacion(Cotizacion cotizacion);

    /**
     * Rechaza una cotización.
     *
     * @param cotizacion Cotización a rechazar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean rechazarCotizacion(Cotizacion cotizacion);

    /**
     * Marca una cotización como en espera.
     *
     * @param cotizacion Cotización a marcar como en espera
     */
    void esperarCotizacion(Cotizacion cotizacion);

    /**
     * Obtiene la lista de reportes de daño del cliente actual.
     *
     * @return Lista de reportes de daño
     */
    List<ReporteDano> verMisReportes();

    /**
     * Elimina un reporte de daño.
     *
     * @param reporteDano Reporte de daño a eliminar
     */
    void eliminarReporte(ReporteDano reporteDano);

    /**
     * Edita un reporte de daño.
     *
     * @param reporteDano Reporte de daño a editar
     * @return Reporte editado
     */
    Reportar editarReporte(ReporteDano reporteDano);

    /**
     * Obtiene el historial de pagos del cliente actual.
     *
     * @return Lista de facturas
     */
    List<Factura> verHistorialPagos();

    /**
     * Reporta a un usuario.
     *
     * @param reportar Reporte a realizar
     * @param idUsuario ID del usuario a reportar
     * @return Reporte creado
     */
    Reportar reportarUsuario(Reportar reportar, String idUsuario);

    /**
     * Elimina un reporte de usuario.
     *
     * @param reportar Reporte a eliminar
     * @param idUsuario ID del usuario reportado
     */
    void eliminarReportarUsuario(Reportar reportar, String idUsuario);

    /**
     * Edita un reporte de usuario.
     *
     * @param reportar Reporte a editar
     * @param idUsuario ID del usuario reportado
     */
    void editarReportarUsuario(Reportar reportar, String idUsuario);
}
