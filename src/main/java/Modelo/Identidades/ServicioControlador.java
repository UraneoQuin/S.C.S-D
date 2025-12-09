package Modelo.Identidades;

import java.util.List;

public interface ServicioControlador {
    boolean registrarServicio(Servicio servicio);
    void actualizarServicio(Servicio servicio);
    List<Servicio> listarServicios();
    void eliminarServicio(int idServicio);
}