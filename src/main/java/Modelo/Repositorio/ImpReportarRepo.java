package Modelo.Repositorio;

import Modelo.Identidades.Reportar;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ImpReportarRepo implements ReportarRepo {
    private Map<String, Reportar> reportesDB = new HashMap<>();

    @Override
    public void insertar(String idReporte, Reportar reporte) {
        reportesDB.put(idReporte, reporte);
        System.out.println("Reporte insertado: " + idReporte);
    }

    @Override
    public Reportar consultar(String idReporte) {
        return reportesDB.get(idReporte);
    }

    @Override
    public List<Reportar> consultarTodos() {
        return new ArrayList<>(reportesDB.values());
    }

    @Override
    public void actualizar(String idReporte, Reportar reporte) {
        if (reportesDB.containsKey(idReporte)) {
            reportesDB.put(idReporte, reporte);
            System.out.println("Reporte actualizado: " + idReporte);
        } else {
            System.out.println("No se puede actualizar, reporte no encontrado: " + idReporte);
        }
    }

    @Override
    public void eliminar(String idReporte) {
        if (reportesDB.remove(idReporte) != null) {
            System.out.println("Reporte eliminado: " + idReporte);
        } else {
            System.out.println("No se puede eliminar, reporte no encontrado: " + idReporte);
        }
    }
}
