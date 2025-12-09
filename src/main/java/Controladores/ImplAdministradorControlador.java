package Controladores;

import Modelo.Identidades.*;
import Modelo.Repositorio.ImpAdministradorRepo;
import Modelo.Repositorio.ImpClienteRepo;
import Modelo.Repositorio.ImpPrestadorRepo;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del controlador de administrador.
 */
public class ImplAdministradorControlador implements AdministradorControlador {

    Administrador administradorActual;
    private ImpAdministradorRepo administradorRepo;
    private ImpPrestadorRepo prestadorRepo;
    private ImpClienteRepo clienteRepo;

    public ImplAdministradorControlador() {
        this.administradorRepo = new ImpAdministradorRepo();
        this.prestadorRepo = new ImpPrestadorRepo();
        this.clienteRepo = new ImpClienteRepo();

        // Registrar el administrador por defecto si es la primera ejecución
        Administrador adminDefault = Administrador.getInstance("ADM001", "Administrador Sistema", 
                                                      "admin@sistema.com", "admin123", "123456789");
        administradorRepo.insertar(adminDefault.getIdAdministrador(), adminDefault);
    }

    @Override
    public boolean iniciarSesion(Administrador administrador)
    {
        Administrador adminEnRepo = administradorRepo.consultar(administrador.getIdAdministrador());
        if(adminEnRepo == null)
        {
            System.out.println("Usuario no encontrado");
            return false;
        }
        else if(adminEnRepo.validarCredenciales(administrador.getCorreo(), administrador.getContrasena()))
        {
            this.administradorActual = adminEnRepo;
            return true;
        }
        else 
        {
            System.out.println("Credenciales incorrectas");
            return false;
        }
    }

    @Override
    public void cerrarSesion(Administrador administrador)
    {
        if (this.administradorActual != null && 
            this.administradorActual.getIdAdministrador().equals(administrador.getIdAdministrador())) {
            this.administradorActual = null;
            System.out.println("Sesión cerrada correctamente");
        } else {
            System.out.println("No hay sesión activa para cerrar");
        }
    }

    @Override
    public Administrador editarPerfil(Administrador administrador)
    {
        Administrador adminExistente = administradorRepo.consultar(administrador.getIdAdministrador());
        if (adminExistente != null) {
            // Actualizar solo los campos permitidos
            adminExistente.setNombreCompleto(administrador.getNombreCompleto());
            adminExistente.setCorreo(administrador.getCorreo());
            adminExistente.setTelefono(administrador.getTelefono());
            // La contraseña generalmente requiere validación adicional
            if (administrador.getContrasena() != null && !administrador.getContrasena().isEmpty()) {
                adminExistente.setContrasena(administrador.getContrasena());
            }

            // Actualizar en el repositorio
            administradorRepo.actualizar(adminExistente.getIdAdministrador(), adminExistente);

            // Si es el administrador actual, actualizar la referencia
            if (this.administradorActual != null && 
                this.administradorActual.getIdAdministrador().equals(adminExistente.getIdAdministrador())) {
                this.administradorActual = adminExistente;
            }

            return adminExistente;
        } else {
            System.out.println("Administrador no encontrado");
            return null;
        }
    }

    @Override
    public Administrador verPerfil(Administrador administrador)
    {
        return administradorRepo.consultar(administrador.getIdAdministrador());
    }

    @Override
    public void gestionarCategoria(PrestadorServicios prestadorServicios)
    {
    }

    @Override
    public List<PrestadorServicios> verPrestadoresServicios() {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para ver prestadores de servicios");
            return new ArrayList<>();
        }
        return administradorActual.leerPrestadorServicios();
    }

    @Override
    public void eliminarPrestadorServicios(PrestadorServicios prestadorServicios) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para eliminar prestadores de servicios");
            return;
        }
        administradorActual.eliminarPrestadorServicios(prestadorServicios);
    }

    @Override
    public boolean habilitarPrestador(PrestadorServicios prestadorServicios) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para habilitar prestadores de servicios");
            return false;
        }
        try {
            // Podríamos agregar un método específico en Administrador si es necesario
            administradorActual.editarPrestadorServicios(prestadorServicios);
            return true;
        } catch (Exception e) {
            System.out.println("Error al habilitar prestador: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Postulacion> verPostulaciones()
    {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para ver postulaciones");
            return new ArrayList<>();
        }
        return administradorActual.leerPostulacion();
    }

    @Override
    public boolean aceptarPostulacion(Postulacion postulacion) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para aceptar postulaciones");
            return false;
        }
        try {
            administradorActual.aceptarPostulacion(postulacion);
            return true;
        } catch (Exception e) {
            System.out.println("Error al aceptar postulación: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean rechazarPostulacion(Postulacion postulacion) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para rechazar postulaciones");
            return false;
        }
        try {
            administradorActual.rechazarPostulacion(postulacion);
            return true;
        } catch (Exception e) {
            System.out.println("Error al rechazar postulación: " + e.getMessage());
            return false;
        }
    }

    @Override
    public void esperarPostulacion(Postulacion postulacion) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para marcar postulaciones en espera");
            return;
        }
        administradorActual.esperarPostulacion(postulacion);
    }

    @Override
    public List<PQR> verPQRs() {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para ver PQRs");
            return new ArrayList<>();
        }
        return administradorActual.leerPQR();
    }

    @Override
    public boolean aceptarPQR(PQR pqr) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para aceptar PQRs");
            return false;
        }
        try {
            administradorActual.aceptarPQR(pqr);
            return true;
        } catch (Exception e) {
            System.out.println("Error al aceptar PQR: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean rechazarPQR(PQR pqr) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para rechazar PQRs");
            return false;
        }
        try {
            administradorActual.rechazarPQR(pqr);
            return true;
        } catch (Exception e) {
            System.out.println("Error al rechazar PQR: " + e.getMessage());
            return false;
        }
    }

    @Override
    public void esperarPQR(PQR pqr) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para marcar PQRs en espera");
            return;
        }
        administradorActual.esperarPQR(pqr);
    }

    @Override
    public List<Reportar> verReportarUsuario() {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para ver reportes");
            return new ArrayList<>();
        }
        return administradorActual.leerReportes();
    }

    @Override
    public boolean aceptarReporte(Reportar reportar) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para aceptar reportes");
            return false;
        }
        try {
            administradorActual.aceptarReporte(reportar);
            return true;
        } catch (Exception e) {
            System.out.println("Error al aceptar reporte: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean rechazarReporte(Reportar reportar) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para rechazar reportes");
            return false;
        }
        try {
            administradorActual.rechazarReporte(reportar);
            return true;
        } catch (Exception e) {
            System.out.println("Error al rechazar reporte: " + e.getMessage());
            return false;
        }
    }

    @Override
    public void esperarReporte(Reportar reportar)
    {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para marcar reportes en espera");
            return;
        }
        administradorActual.esperarReporte(reportar);
    }

    @Override
    public List<Cliente> verClientes()
    {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para ver clientes");
            return new ArrayList<>();
        }
        return administradorActual.leerCliente();
    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        if (administradorActual == null) {
            System.out.println("Debe iniciar sesión para eliminar clientes");
            return;
        }
        administradorActual.eliminarCliente(cliente);
    }
}


