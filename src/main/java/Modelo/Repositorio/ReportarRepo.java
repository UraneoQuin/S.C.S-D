package Modelo.Repositorio;

import Modelo.Identidades.Reportar;

import java.util.List;

public interface ReportarRepo {
    void insertar(String idReporte, Reportar reporte);
    Reportar consultar(String idReporte);
    List<Reportar> consultarTodos();
    void actualizar(String idReporte, Reportar reporte);
    void eliminar(String idReporte);
}
