package Modelo.Repositorio;

public interface ReporteRepo<IDreporte, Reporte>
{
    public void Insertar(IDreporte idreporte, Reporte reporte);
    public Reporte Consultar(IDreporte idreporte);
    public void Actualizar(IDreporte idreporte, Reporte reporte);
    public void Eliminar(IDreporte idreporte);
}
