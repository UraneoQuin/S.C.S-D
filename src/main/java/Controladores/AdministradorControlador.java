package Controladores;

import Modelo.Identidades.*;

import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para un controlador de administrador.
 */
public interface AdministradorControlador {
    /**
     * Inicia sesión de un administrador en el sistema.
     *
     * @param administrador Administrador que intenta iniciar sesión
     * @return true si el inicio de sesión fue exitoso, false en caso contrario
     */
    boolean iniciarSesion(Administrador administrador);

    /**
     * Cierra la sesión de un administrador en el sistema.
     *
     * @param administrador Administrador que cierra sesión
     */
    void cerrarSesion(Administrador administrador);

    /**
     * Edita el perfil de un administrador.
     *
     * @param administrador Administrador con los datos actualizados
     * @return Administrador actualizado
     */
    Administrador editarPerfil(Administrador administrador);

    /**
     * Obtiene el perfil de un administrador.
     *
     * @param administrador Administrador a consultar
     * @return Administrador consultado
     */
    Administrador verPerfil(Administrador administrador);

    /**
     * Gestiona la categoría de un prestador de servicios.
     *
     * @param prestadorServicios Prestador de servicios a gestionar
     */
    void gestionarCategoria(PrestadorServicios prestadorServicios);

    /**
     * Obtiene la lista de todos los prestadores de servicios.
     *
     * @return Lista de prestadores de servicios
     */
    List<PrestadorServicios> verPrestadoresServicios();

    /**
     * Elimina un prestador de servicios del sistema.
     *
     * @param prestadorServicios Prestador de servicios a eliminar
     */
    void eliminarPrestadorServicios(PrestadorServicios prestadorServicios);

    /**
     * Habilita un prestador de servicios en el sistema.
     *
     * @param prestadorServicios Prestador de servicios a habilitar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean habilitarPrestador(PrestadorServicios prestadorServicios);

    /**
     * Obtiene la lista de todas las postulaciones.
     *
     * @return Lista de postulaciones
     */
    List<Postulacion> verPostulaciones();

    /**
     * Acepta una postulación.
     *
     * @param postulacion Postulación a aceptar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean aceptarPostulacion(Postulacion postulacion);

    /**
     * Rechaza una postulación.
     *
     * @param postulacion Postulación a rechazar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean rechazarPostulacion(Postulacion postulacion);

    /**
     * Marca una postulación como en espera.
     *
     * @param postulacion Postulación a marcar como en espera
     */
    void esperarPostulacion(Postulacion postulacion);

    /**
     * Obtiene la lista de todos los PQR.
     *
     * @return Lista de PQR
     */
    List<PQR> verPQRs();

    /**
     * Acepta un PQR.
     *
     * @param pqr PQR a aceptar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean aceptarPQR(PQR pqr);

    /**
     * Rechaza un PQR.
     *
     * @param pqr PQR a rechazar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean rechazarPQR(PQR pqr);

    /**
     * Marca un PQR como en espera.
     *
     * @param pqr PQR a marcar como en espera
     */
    void esperarPQR(PQR pqr);

    /**
     * Obtiene la lista de todos los reportes de usuario.
     *
     * @return Lista de reportes de usuario
     */
    List<Reportar> verReportarUsuario();

    /**
     * Acepta un reporte.
     *
     * @param reportar Reporte a aceptar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean aceptarReporte(Reportar reportar);

    /**
     * Rechaza un reporte.
     *
     * @param reportar Reporte a rechazar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean rechazarReporte(Reportar reportar);

    /**
     * Marca un reporte como en espera.
     *
     * @param reportar Reporte a marcar como en espera
     */
    void esperarReporte(Reportar reportar);

    /**
     * Obtiene la lista de todos los clientes.
     *
     * @return Lista de clientes
     */
    List<Cliente> verClientes();

    /**
     * Elimina un cliente del sistema.
     *
     * @param cliente Cliente a eliminar
     */
    void eliminarCliente(Cliente cliente);
}
