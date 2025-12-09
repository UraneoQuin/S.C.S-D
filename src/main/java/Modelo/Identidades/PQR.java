package Modelo.Identidades;


import java.util.Date;


public class PQR {
    private String id;
    private String titulo;
    private String descripcion;
    private String idCliente;
    private String idPrestador;
    private Date fechaCreacion;
    private Date fechaActualizacion;
    private String estado;
    private String tipoSolicitud; // PETICION, QUEJA, RECLAMO
    private String respuesta;

    /**
     * Constructor por defecto.
     */
    public PQR() {
        this.fechaCreacion = new Date();
    }

    /**
     * Constructor con parámetros básicos.
     * 
     * @param id ID único del PQR
     * @param titulo Título del PQR
     * @param descripcion Descripción detallada del PQR
     * @param idCliente ID del cliente que genera el PQR
     */
    public PQR(String id, String titulo, String descripcion, String idCliente) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.idCliente = idCliente;
        this.fechaCreacion = new Date();
        this.estado = "NUEVO";
    }

    /**
     * Obtiene el ID del PQR.
     * @return ID del PQR
     */
    public String getId() {
        return id;
    }

    /**
     * Establece el ID del PQR.
     * @param id Nuevo ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obtiene el título del PQR.
     * @return Título del PQR
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Establece el título del PQR.
     * @param titulo Nuevo título
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene la descripción del PQR.
     * @return Descripción del PQR
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del PQR.
     * @param descripcion Nueva descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el ID del cliente.
     * @return ID del cliente
     */
    public String getIdCliente() {
        return idCliente;
    }

    /**
     * Establece el ID del cliente.
     * @param idCliente Nuevo ID del cliente
     */
    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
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
     * Obtiene la fecha de creación del PQR.
     * @return Fecha de creación
     */
    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     * Establece la fecha de creación del PQR.
     * @param fechaCreacion Nueva fecha de creación
     */
    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /**
     * Obtiene la fecha de actualización del PQR.
     * @return Fecha de actualización
     */
    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    /**
     * Establece la fecha de actualización del PQR.
     * @param fechaActualizacion Nueva fecha de actualización
     */
    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    /**
     * Obtiene el estado del PQR.
     * @return Estado del PQR
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Establece el estado del PQR.
     * @param estado Nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
        this.fechaActualizacion = new Date();
    }

    /**
     * Obtiene el tipo de solicitud del PQR.
     * @return Tipo de solicitud
     */
    public String getTipoSolicitud() {
        return tipoSolicitud;
    }

    /**
     * Establece el tipo de solicitud del PQR.
     * @param tipoSolicitud Nuevo tipo de solicitud
     */
    public void setTipoSolicitud(String tipoSolicitud) {
        this.tipoSolicitud = tipoSolicitud;
    }

    /**
     * Obtiene la respuesta al PQR.
     * @return Respuesta al PQR
     */
    public String getRespuesta() {
        return respuesta;
    }

    /**
     * Establece la respuesta al PQR.
     * @param respuesta Nueva respuesta
     */
    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
        this.fechaActualizacion = new Date();
    }
}
