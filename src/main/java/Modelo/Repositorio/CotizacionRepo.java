package Modelo.Repositorio;

public interface CotizacionRepo<IDcotizacion, Cotizacion>
{
    public void Insertar(IDcotizacion idcotizacion, Cotizacion cotizacion);
    public Cotizacion Consultar(IDcotizacion idcotizacion);
    public void Actualizar(IDcotizacion idcotizacion, Cotizacion cotizacion);
    public void Eliminar(IDcotizacion idcotizacion);
}
