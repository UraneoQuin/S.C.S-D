package Modelo.Identidades;

import java.util.ArrayList;
import java.util.List;

public class Administrador {
    private static Administrador singletonInstance;

    private String idAdministrador;
    private String nombreCompleto;
    private String correo;
    private String contrasena;
    private String telefono;

    protected Administrador(String idAdministrador, String nombreCompleto, String correo,
                            String contrasena, String telefono) {
        validarDatos(idAdministrador, nombreCompleto, correo, contrasena, telefono);

        this.idAdministrador = idAdministrador;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.contrasena = contrasena;
        this.telefono = telefono;
    }

    public Administrador() {

    }

    public static synchronized Administrador getInstance(String idAdministrador, 
            String nombreCompleto, String correo, String contrasena, String telefono) {
        if (singletonInstance == null) {
            singletonInstance = new Administrador(idAdministrador, nombreCompleto, 
                                                correo, contrasena, telefono);
        }
        return singletonInstance;
    }

    // Método para reiniciar el singleton (útil para tests)
    public static void resetInstance() {
        singletonInstance = null;
    }

    private void validarDatos(String idAdministrador, String nombreCompleto, 
                            String correo, String contrasena, String telefono) {
        if (idAdministrador == null || idAdministrador.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede estar vacío");
        }
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (correo == null || !correo.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Correo electrónico inválido");
        }
        if (contrasena == null || contrasena.length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres");
        }
        if (telefono == null || !telefono.matches("\\d+")) {
            throw new IllegalArgumentException("Teléfono inválido");
        }
    }

    // Getters
    public String getIdAdministrador() { return idAdministrador; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
    public String getContrasena() { return contrasena; }
    public String getTelefono() { return telefono; }

    // Setters con validación
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public void setCorreo(String correo) {
        if (correo == null || !correo.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Correo electrónico inválido");
        }
        this.correo = correo;
    }

    public void setContrasena(String contrasena) {
        if (contrasena == null || contrasena.length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres");
        }
        this.contrasena = contrasena;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("\\d+")) {
            throw new IllegalArgumentException("Teléfono inválido");
        }
        this.telefono = telefono;
    }

    public boolean validarCredenciales(String correo, String contrasena) {
        return this.correo.equals(correo) && this.contrasena.equals(contrasena);
    }

    // Métodos para gestionar Postulaciones
    public List<Postulacion> leerPostulacion() {
        return new ArrayList<>();
    }

    public void aceptarPostulacion(Postulacion postulacion) {
        // Implementación pendiente
    }

    public void rechazarPostulacion(Postulacion postulacion) {
        // Implementación pendiente
    }

    public void esperarPostulacion(Postulacion postulacion) {
        // Implementación pendiente
    }

    // Métodos para gestionar PrestadorServicios
    public PrestadorServicios crearPrestadorServicios() {
        return null; // Implementación pendiente
    }

    public List<PrestadorServicios> leerPrestadorServicios() {
        return new ArrayList<>();
    }

    public void editarPrestadorServicios(PrestadorServicios prestador) {
        // Implementación pendiente
    }

    public void eliminarPrestadorServicios(PrestadorServicios prestador) {
        // Implementación pendiente
    }

    // Métodos para gestionar Clientes
    public List<Cliente> leerCliente() {
        return new ArrayList<>();
    }

    public void eliminarCliente(Cliente cliente) {
        // Implementación pendiente
    }

    // Métodos para gestionar PQRs
    public List<PQR> leerPQR() {
        return new ArrayList<>();
    }

    public void aceptarPQR(PQR pqr) {
        // Implementación pendiente
    }

    public void rechazarPQR(PQR pqr) {
        // Implementación pendiente
    }

    public void esperarPQR(PQR pqr) {
        // Implementación pendiente
    }

    // Métodos para gestionar Reportes
    public List<Reportar> leerReportes() {
        return new ArrayList<>();
    }

    public void aceptarReporte(Reportar reporte) {
        // Implementación pendiente
    }

    public void rechazarReporte(Reportar reporte) {
        // Implementación pendiente
    }

    public void esperarReporte(Reportar reporte) {
        // Implementación pendiente
    }
}