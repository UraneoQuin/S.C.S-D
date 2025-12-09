package Modelo.Repositorio;

public interface PrestadorRepo<IDprestador, Prestador>
{
    public void Insertar(IDprestador idPrestador, Prestador prestador);
    public Prestador Consultar(IDprestador idPrestador);
    public void Actualizar(IDprestador idPrestador, Prestador prestador);
    public void Eliminar(IDprestador idPrestador);
}
