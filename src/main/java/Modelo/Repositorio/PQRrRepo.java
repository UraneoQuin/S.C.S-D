package Modelo.Repositorio;

public interface PQRrRepo<IDpqr, PQR>
{
    public void Insertar(IDpqr idpqr, PQR pqr);
    public PQR Consultar(IDpqr idpqr);
    public void Actualizar(IDpqr idpqr, PQR pqr);
    public void Eliminar(IDpqr idpqr);
}
