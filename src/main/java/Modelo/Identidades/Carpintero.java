package Modelo.Identidades;

/**
 * Clase que representa a un carpintero, el cual es un tipo de prestador de servicios.
 */
public class Carpintero extends PrestadorServicios {

    /**
     * Constructor para la clase Carpintero.
     * 
     * @param idPrestador ID del prestador
     * @param nombreCompleto Nombre completo del carpintero
     * @param correo Correo del carpintero
     * @param contrasena Contraseña del carpintero
     * @param licencia Licencia del carpintero
     * @param calificacion Calificación del carpintero
     * @param especialidad Especialidad del carpintero
     * @param ubicacion Ubicación del carpintero
     * @param telefono Teléfono del carpintero
     * @param descripcion Descripción del carpintero
     */
    public Carpintero(String idPrestador, String nombreCompleto, String correo, String contrasena, String licencia,
                      Float calificacion, String especialidad, String ubicacion, String telefono, String descripcion) {
        super(idPrestador, nombreCompleto, correo, contrasena, licencia, calificacion, especialidad, ubicacion,
                telefono, descripcion);
    }
}
