package Modelo.Identidades;

/**
 * Clase abstracta que representa a un prestador de servicios en el sistema.
 * Implementa Prototipo para permitir la clonación de objetos.
 */
public abstract class PrestadorServicios implements Prototipo, Cloneable {
    private String idPrestador;
    private String nombreCompleto;
    private String correo;
    private String contrasena;
    private String licencia;
    private Float calificacion;
    private String especialidad;
    private String ubicacion;
    private String telefono;
    private String descripcion;

    /**
     * Constructor para la clase PrestadorServicios.
     * 
     * @param idPrestador ID del prestador
     * @param nombreCompleto Nombre completo del prestador
     * @param correo Correo del prestador
     * @param contrasena Contraseña del prestador
     * @param licencia Licencia del prestador
     * @param calificacion Calificación del prestador
     * @param especialidad Especialidad del prestador
     * @param ubicacion Ubicación del prestador
     * @param telefono Teléfono del prestador
     * @param descripcion Descripción del prestador
     */
    public PrestadorServicios(String idPrestador, String nombreCompleto, String correo, String contrasena, String licencia,
                              Float calificacion, String especialidad, String ubicacion, String telefono, String descripcion) {
        this.idPrestador = idPrestador;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.contrasena = contrasena;
        this.licencia = licencia;
        this.calificacion = calificacion;
        this.especialidad = especialidad;
        this.ubicacion = ubicacion;
        this.telefono = telefono;
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el ID del prestador.
     * @return ID del prestador
     */
    public String getIdPrestador() {
        return idPrestador;
    }

    /**
     * Establece el ID del prestador.
     * @param idPrestador Nuevo ID del prestador
     */
    public void setIdPrestador(String idPrestador) {
        this.idPrestador = idPrestador;
    }

    /**
     * Obtiene el nombre completo del prestador.
     * @return Nombre completo
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Establece el nombre completo del prestador.
     * @param nombreCompleto Nuevo nombre completo
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene el correo del prestador.
     * @return Correo
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece el correo del prestador.
     * @param correo Nuevo correo
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene la contraseña del prestador.
     * @return Contraseña
     */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Establece la contraseña del prestador.
     * @param contrasena Nueva contraseña
     */
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    /**
     * Obtiene la licencia del prestador.
     * @return Licencia
     */
    public String getLicencia() {
        return licencia;
    }

    /**
     * Establece la licencia del prestador.
     * @param licencia Nueva licencia
     */
    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    /**
     * Obtiene la calificación del prestador.
     * @return Calificación
     */
    public Float getCalificacion() {
        return calificacion;
    }

    /**
     * Establece la calificación del prestador.
     * @param calificacion Nueva calificación
     */
    public void setCalificacion(Float calificacion) {
        this.calificacion = calificacion;
    }

    /**
     * Obtiene la especialidad del prestador.
     * @return Especialidad
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Establece la especialidad del prestador.
     * @param especialidad Nueva especialidad
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    /**
     * Obtiene la ubicación del prestador.
     * @return Ubicación
     */
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     * Establece la ubicación del prestador.
     * @param ubicacion Nueva ubicación
     */
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    /**
     * Obtiene el teléfono del prestador.
     * @return Teléfono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el teléfono del prestador.
     * @param telefono Nuevo teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Obtiene la descripción del prestador.
     * @return Descripción
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del prestador.
     * @param descripcion Nueva descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public Object clonar() throws CloneNotSupportedException {
        return super.clone();
    }

    /**
     * Realiza una cotización.
     * 
     * @return Cotización creada
     */
    public Cotizacion realizarCotizacion() {
        // TODO: Implementar lógica para realizar cotización
        return null;
    }

    /**
     * Elimina una cotización.
     */
    public void eliminarCotizacion() {
        // TODO: Implementar lógica para eliminar cotización
    }

    /**
     * Publica una cotización.
     */
    public void publicarCotizacion() {
        // TODO: Implementar lógica para publicar cotización
    }

    /**
     * Edita una cotización.
     */
    public void editarCotizacion() {
        // TODO: Implementar lógica para editar cotización
    }

    /**
     * Lee una solicitud.
     */
    public void leerSolicitud() {
        // TODO: Implementar lógica para leer solicitud
    }

    /**
     * Rechaza una solicitud.
     */
    public void rechazarSolicitud() {
        // TODO: Implementar lógica para rechazar solicitud
    }

    /**
     * Acepta una solicitud.
     */
    public void aceptarSolicitud() {
        // TODO: Implementar lógica para aceptar solicitud
    }

    /**
     * Realiza un PQR.
     * 
     * @return PQR creado
     */
    public PQR realizarPQR() {
        // TODO: Implementar lógica para realizar PQR
        return null;
    }

    /**
     * Publica un PQR.
     */
    public void publicarPQR() {
        // TODO: Implementar lógica para publicar PQR
    }

    /**
     * Elimina un PQR.
     */
    public void eliminarPQR() {
        // TODO: Implementar lógica para eliminar PQR
    }

    /**
     * Edita un PQR.
     * 
     * @return PQR editado
     */
    public PQR editarPQR() {
        // TODO: Implementar lógica para editar PQR
        return null;
    }

    /**
     * Ingresa una tarjeta de crédito.
     * 
     * @return Tarjeta de crédito ingresada
     */
    public TarjetaCredito ingresarTarjeta() {
        // TODO: Implementar lógica para ingresar tarjeta
        return null;
    }

    /**
     * Reporta a un usuario.
     * 
     * @return Reporte creado
     */
    public Reportar reportarUsuario() {
        // TODO: Implementar lógica para reportar usuario
        return null;
    }

    /**
     * Elimina un reporte.
     */
    public void eliminarReporte() {
        // TODO: Implementar lógica para eliminar reporte
    }

    /**
     * Edita un reporte.
     * 
     * @return Reporte editado
     */
    public Reportar editarReporte() {
        // TODO: Implementar lógica para editar reporte
        return null;
    }
}
