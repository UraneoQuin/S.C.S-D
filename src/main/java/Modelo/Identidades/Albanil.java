package Modelo.Identidades;


public class Albanil extends PrestadorServicios {

    /**
     * Constructor para la clase Albanil.
     *
     * @param idPrestador ID del prestador
     * @param nombreCompleto Nombre completo del albañil
     * @param correo Correo del albañil
     * @param contrasena Contraseña del albañil
     * @param licencia Licencia del albañil
     * @param calificacion Calificación del albañil
     * @param especialidad Especialidad del albañil
     * @param ubicacion Ubicación del albañil
     * @param telefono Teléfono del albañil
     * @param descripcion Descripción del albañil
     */
    public Albanil(String idPrestador, String nombreCompleto, String correo, String contrasena, String licencia,
                   Float calificacion, String especialidad, String ubicacion, String telefono, String descripcion) {
        super(idPrestador, nombreCompleto, correo, contrasena, licencia, calificacion, especialidad, ubicacion,
                telefono, descripcion);
    }
}
