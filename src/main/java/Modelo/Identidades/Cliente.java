package Modelo.Identidades;

/**
 * Clase que representa a un cliente en el sistema.
 */
public class Cliente {
    private String nombreCompleto;
    private String correo;
    private String contrasena;
    private String descripcion;
    private String telefono;
    private String ubicacion;
    private TarjetaCredito tarjetaCredito;
    private String id;

    private Cliente(Builder builder) {
        this.nombreCompleto = builder.nombreCompleto;
        this.correo = builder.correo;
        this.contrasena = builder.contrasena;
        this.descripcion = builder.descripcion;
        this.ubicacion = builder.ubicacion;
        this.telefono = builder.telefono;
        this.tarjetaCredito = builder.tarjetaCredito;
        this.id = builder.id;
    }

    /**
     * Obtiene el nombre completo del cliente.
     * @return Nombre completo
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Obtiene el correo del cliente.
     * @return Correo
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Obtiene la contraseña del cliente.
     * @return Contraseña
     */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Obtiene la descripción del cliente.
     * @return Descripción
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Obtiene el teléfono del cliente.
     * @return Teléfono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene la ubicación del cliente.
     * @return Ubicación
     */
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     * Obtiene la tarjeta de crédito del cliente.
     * @return Tarjeta de crédito
     */
    public TarjetaCredito getTarjetaCredito() {
        return tarjetaCredito;
    }

    /**
     * Obtiene el ID del cliente.
     * @return ID
     */
    public String getId() {
        return id;
    }

    /**
     * Builder para construir objetos Cliente.
     */
    public static class Builder {
        private String nombreCompleto;
        private String correo;
        private String contrasena;
        private String descripcion;
        private String telefono;
        private String ubicacion;
        private TarjetaCredito tarjetaCredito;
        private String id;

        /**
         * Constructor para el Builder de Cliente.
         * 
         * @param nombreCompleto Nombre completo del cliente
         * @param correo Correo del cliente
         * @param contrasena Contraseña del cliente
         * @param id ID del cliente
         */
        public Builder(String nombreCompleto, String correo, String contrasena, String id) {
            this.nombreCompleto = nombreCompleto;
            this.correo = correo;
            this.contrasena = contrasena;
            this.id = id;
        }

        /**
         * Establece la descripción del cliente.
         * 
         * @param descripcion Descripción del cliente
         * @return Builder para encadenamiento
         */
        public Builder setDescripcion(String descripcion) {
            this.descripcion = descripcion;
            return this;
        }

        /**
         * Establece el teléfono del cliente.
         * 
         * @param telefono Teléfono del cliente
         * @return Builder para encadenamiento
         */
        public Builder setTelefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

        /**
         * Establece la ubicación del cliente.
         * 
         * @param ubicacion Ubicación del cliente
         * @return Builder para encadenamiento
         */
        public Builder setUbicacion(String ubicacion) {
            this.ubicacion = ubicacion;
            return this;
        }

        /**
         * Establece la tarjeta de crédito del cliente.
         * 
         * @param tarjetaCredito Tarjeta de crédito del cliente
         * @return Builder para encadenamiento
         */
        public Builder setTarjetaCredito(TarjetaCredito tarjetaCredito) {
            this.tarjetaCredito = tarjetaCredito;
            return this;
        }

        /**
         * Construye un objeto Cliente con los valores establecidos.
         * 
         * @return Cliente construido
         */
        public Cliente build() {
            return new Cliente(this);
        }
    }

    /**
     * Clase de servicio para operaciones de Cliente.
     */
    public static class ClienteServicio {
        private Cliente cliente;

        /**
         * Constructor para ClienteServicio.
         * 
         * @param cliente Cliente asociado al servicio
         */
        public ClienteServicio(Cliente cliente) {
            this.cliente = cliente;
        }

        /**
         * Realiza un reporte de daño.
         * 
         * @return Reporte de daño creado
         */
        public ReporteDano realizarReporte() {
            // TODO: Implementar lógica para realizar reporte
            return null;
        }

        /**
         * Publica un reporte de daño.
         */
        public void publicarReporte() {
            // TODO: Implementar lógica para publicar reporte
        }

        /**
         * Elimina un reporte de daño.
         */
        public void eliminarReporte() {
            // TODO: Implementar lógica para eliminar reporte
        }

        /**
         * Lee las cotizaciones disponibles.
         * 
         * @return Cotización leída
         */
        public Cotizacion leerCotizaciones() {
            // TODO: Implementar lógica para leer cotizaciones
            return null;
        }

        /**
         * Acepta una cotización.
         */
        public void aceptarCotizacion() {
            // TODO: Implementar lógica para aceptar cotización
        }

        /**
         * Cancela una cotización.
         */
        public void cancelarCotizacion() {
            // TODO: Implementar lógica para cancelar cotización
        }

        /**
         * Reporta una publicación.
         */
        public void reportarPublicacion() {
            // TODO: Implementar lógica para reportar publicación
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
         * Paga con tarjeta de crédito.
         * 
         * @return Tarjeta de crédito utilizada
         */
        public TarjetaCredito pagarTarjeta() {
            // TODO: Implementar lógica para pagar con tarjeta
            return null;
        }

        /**
         * Realiza una postulación.
         * 
         * @return Postulación creada
         */
        public Postulacion realizarPostulacion() {
            // TODO: Implementar lógica para realizar postulación
            return null;
        }

        /**
         * Elimina una postulación.
         */
        public void eliminarPostulacion() {
            // TODO: Implementar lógica para eliminar postulación
        }

        /**
         * Publica una postulación.
         */
        public void publicarPostulacion() {
            // TODO: Implementar lógica para publicar postulación
        }

        /**
         * Lee una factura.
         * 
         * @return Factura leída
         */
        public Factura leerFactura() {
            // TODO: Implementar lógica para leer factura
            return null;
        }

        /**
         * Paga una factura.
         */
        public void pagarFactura() {
            // TODO: Implementar lógica para pagar factura
        }

        /**
         * Cancela una factura.
         */
        public void cancelarFactura() {
            // TODO: Implementar lógica para cancelar factura
        }
    }
}
